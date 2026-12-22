"""Test platform selection and release verification without hosted runners."""

from contextlib import chdir
import os
from pathlib import Path
import re
import subprocess
import sys
import tempfile
import textwrap
import unittest
from unittest.mock import patch

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / ".github/scripts"))
import ci_paths
import release_verification as release


def workflow_text(workflow):
    path = ROOT / ".github/workflows" / workflow
    # A renamed-inactive workflow keeps its tests runnable while it is disabled.
    if not path.exists():
        path = path.with_name(path.name + ".disabled")
    return path.read_text()


def step_script(workflow, step):
    body = workflow_text(workflow).split(f"- name: {step}\n", 1)[1].split("        run: |\n", 1)[1]
    lines = []
    for line in body.splitlines():
        if line and not line.startswith("          "):
            break
        lines.append(line[10:])
    return "\n".join(lines)



class PathSelectionTest(unittest.TestCase):
    def test_shared_sources_and_resources_select_android(self):
        result = ci_paths.classify([
            "shared/src/commonMain/kotlin/Player.kt", "shared/src/commonTest/kotlin/Test.kt",
            "shared/src/commonMain/composeResources/values-pl/strings.xml", "docs/checks.md",
        ])
        self.assertEqual(result, {"android": True, "repository": True})

    def test_android_sources_and_workflows_select_android(self):
        for path in ("androidApp/src/Test.kt", "shared/src/androidMain/Test.kt", "shared/src/jvmSharedMain/Http.kt",
                     ".github/workflows/reusable-android-build.yml"):
            with self.subTest(path=path):
                self.assertTrue(ci_paths.classify([path])["android"])

    def test_repository_only_changes_skip_android(self):
        result = ci_paths.classify(["docs/checks.md", "README.md", "scripts/deps.sh"])
        self.assertFalse(result["android"])
        self.assertTrue(result["repository"])

    def test_global_inputs_and_unknown_paths_select_every_check(self):
        for path in ("gradlew", "gradlew.bat", "gradle.properties", "gradle/libs.versions.toml", "shared/build.gradle.kts",
                     "buildSrc/src/main/kotlin/Task.kt", ".github/actions/prepare-ci-gradle/action.yml",
                     ".github/workflows/release.yml", "new-module/src/New.kt"):
            with self.subTest(path=path):
                result = ci_paths.classify([path])
                self.assertTrue(all(result[p] for p in ci_paths.PLATFORMS))

    def test_diff_failure_runs_every_check(self):
        with tempfile.TemporaryDirectory() as directory:
            output = Path(directory) / "output"
            result = subprocess.run([sys.executable, str(ROOT / ".github/scripts/ci_paths.py"), "--base", "missing"],
                                    capture_output=True, env={**os.environ, "GITHUB_OUTPUT": str(output)})
            self.assertEqual(result.returncode, 0)
            self.assertIn("android=true", output.read_text())


class CIWorkflowTest(unittest.TestCase):
    def test_scheduled_jobs_for_each_change_type(self):
        workflow = (ROOT / ".github/workflows/ci.yml").read_text()
        jobs = dict(re.findall(r"(?ms)^  ([\w-]+):\n(.*?)(?=^  [\w-]+:|\Z)", workflow.split("jobs:\n", 1)[1]))
        self.assertEqual(set(jobs), {"changes", "android"})
        for paths, expected in (
            (["docs/checks.md", "README.md"], {"changes"}),
            (["shared/src/commonMain/kotlin/Player.kt"], {"changes", "android"}),
            (["androidApp/src/main/Player.kt"], {"changes", "android"}),
            (["gradle/libs.versions.toml"], {"changes", "android"}),
        ):
            selected = ci_paths.classify(paths)
            scheduled = set()
            for name, body in jobs.items():
                condition = re.search(r"^    if: (.*)$", body, re.M)
                if not condition:
                    scheduled.add(name)
                    continue
                match = re.search(r"outputs\.([\w-]+)", condition[1])
                if match is None or selected[match[1]]:
                    scheduled.add(name)
            self.assertEqual(scheduled, expected, paths)
        self.assertEqual(workflow.count("uses: ./.github/actions/ci-changes"), 1)
        self.assertIn("cancel-in-progress: true", workflow)
        self.assertIn("assemble: ${{ github.event_name != 'push' }}", jobs["android"])

    def task_arguments(self, workflow, step, replacements=None, **environment):
        script = step_script(workflow, step)
        for key, value in (replacements or {}).items():
            script = script.replace(key, value)
        with tempfile.TemporaryDirectory() as directory:
            root = Path(directory)
            (root / "gradlew").write_text('#!/bin/bash\nprintf "%s\\n" "$@" > "$TASK_LOG"\n')
            (root / "gradlew").chmod(0o755)
            log = root / "tasks"
            output = root / "output"
            output.write_text("")
            result = subprocess.run(["bash", "-c", script], cwd=root, capture_output=True, text=True,
                                    env={**os.environ, "TASK_LOG": str(log), "GITHUB_OUTPUT": str(output), **environment})
            self.assertEqual(result.returncode, 0, result.stderr)
            return log.read_text().splitlines()

    def test_android_keeps_tests_and_lint_without_push_assembly(self):
        for assemble in ("true", "false"):
            tasks = self.task_arguments("reusable-android-build.yml", "Build Android",
                                        BUILD_VARIANT="debug", ASSEMBLE=assemble)
            for task in (":androidApp:ktlintCheck", ":androidApp:lintStandardDebug",
                         ":androidApp:testStandardDebugUnitTest", ":shared:testAndroidHostTest"):
                self.assertIn(task, tasks)
            self.assertEqual(":androidApp:assembleStandardDebug" in tasks, assemble == "true")
        release_tasks = self.task_arguments("reusable-android-build.yml", "Build Android",
                                            BUILD_VARIANT="release", ASSEMBLE="true")
        self.assertIn(":androidApp:assembleStandardRelease", release_tasks)
        self.assertNotIn(":androidApp:testStandardDebugUnitTest", release_tasks)
        self.assertIn("--no-configuration-cache", release_tasks)
        self.assertIn("-x", release_tasks)
        self.assertIn(":androidApp:lintVitalStandardRelease", release_tasks)
        foss_tasks = self.task_arguments("reusable-android-build.yml", "Build Android",
                                         BUILD_VARIANT="foss", ASSEMBLE="true")
        self.assertIn(":androidApp:assembleFossRelease", foss_tasks)
        self.assertIn("--no-build-cache", foss_tasks)


class ReleaseGateTest(unittest.TestCase):
    def setUp(self):
        self.sha = "a" * 40
        self.run = dict(id=12, head_sha=self.sha, head_branch="main", event="push", path=".github/workflows/ci.yml",
                        run_number=7, run_attempt=1, status="completed", conclusion="success", html_url="https://github.com/test/run/12")
        self.job = dict(name="Android / APK", conclusion="success", check_run_url="https://api.github.com/repos/test/repo/check-runs/42",
                        steps=[{"name": "Test Android string generation", "conclusion": "success"}])
        self.check = dict(head_sha=self.sha, status="completed", conclusion="success", app={"slug": "github-actions"})

    def api(self, path):
        if "/check-runs/" in path:
            return [self.check]
        if "/jobs?" in path:
            return [{"jobs": [self.job]}]
        return [{"workflow_runs": [self.run]}]

    def verify(self):
        return release.verify_run("test/repo", self.sha, "ci.yml", "Android / APK", self.api)

    def test_accepts_a_successful_trusted_check(self):
        self.assertEqual(self.verify(), self.run["html_url"])

    def test_rejects_wrong_revision_branch_event_and_workflow(self):
        for key, value in (("head_sha", "b" * 40), ("head_branch", "feature"), ("event", "pull_request"),
                           ("path", ".github/workflows/fake.yml"), ("status", "in_progress"), ("conclusion", "failure")):
            with self.subTest(key=key), patch.dict(self.run, {key: value}):
                with self.assertRaises(ValueError):
                    self.verify()

    def test_rejects_skipped_job_even_if_the_workflow_succeeded(self):
        self.job["conclusion"] = "skipped"
        with self.assertRaisesRegex(ValueError, "required job"):
            self.verify()

    def test_rejects_android_without_verification_steps(self):
        self.job["steps"] = []
        with self.assertRaisesRegex(ValueError, "lacks Android verification"):
            self.verify()

    def test_rejects_check_from_another_revision_or_app(self):
        for change in ({"head_sha": "b" * 40}, {"app": {"slug": "fake"}}, {"conclusion": "skipped"}):
            with patch.dict(self.check, change), self.assertRaises(ValueError):
                self.verify()

    def test_latest_run_must_pass_across_all_api_pages(self):
        failed = {**self.run, "run_number": 8, "conclusion": "failure"}
        with self.assertRaisesRegex(ValueError, "latest run"):
            release.verify_run("test/repo", self.sha, "ci.yml", "Android / APK",
                               lambda _: [{"workflow_runs": [self.run]}, {"workflow_runs": [failed]}])

    def test_no_runs_and_api_errors_fail_closed(self):
        with self.assertRaisesRegex(ValueError, "no trusted"):
            release.verify_run("test/repo", self.sha, "ci.yml", "Android / APK", lambda _: [{"workflow_runs": []}])
        with patch.object(subprocess, "run", return_value=subprocess.CompletedProcess([], 1, "", "secret")):
            with self.assertRaisesRegex(ValueError, "permissions"):
                release.api("test/path")

    def test_non_applicable_workflow_can_be_absent_but_cannot_fail(self):
        self.assertIsNone(release.verify_run("test/repo", self.sha, "ci.yml", "Android / APK",
                                            lambda _: [{"workflow_runs": []}], required=False))
        self.job["conclusion"] = "skipped"
        self.assertIsNone(release.verify_run("test/repo", self.sha, "ci.yml", "Android / APK", self.api, required=False))
        self.run["conclusion"] = "failure"
        with self.assertRaises(ValueError):
            release.verify_run("test/repo", self.sha, "ci.yml", "Android / APK", self.api, required=False)

    def test_caches_keep_credentials_out_and_pull_requests_read_only(self):
        text = (ROOT / ".github/workflows/reusable-android-build.yml").read_text()
        self.assertIn("persist-configuration-cache: 'false'", text)
        self.assertIn("cache-read-only: ${{ inputs.cache-read-only }}", text)

    def test_api_retries_transient_errors_and_never_accepts_missing_evidence(self):
        responses = [subprocess.CompletedProcess([], 1, "", "HTTP 429 rate limit"),
                     subprocess.CompletedProcess([], 0, '[{"workflow_runs": []}]', "")]
        with patch.object(subprocess, "run", side_effect=responses) as call, patch.object(release.time, "sleep") as sleep:
            self.assertEqual(release.api("test/path"), [{"workflow_runs": []}])
            self.assertEqual(call.call_count, 2)
            sleep.assert_called_once_with(2)
        with patch.object(subprocess, "run", return_value=responses[0]), patch.object(release.time, "sleep"):
            with self.assertRaisesRegex(release.ApiError, "rate limits"):
                release.api("test/path")
        with patch.object(subprocess, "run", return_value=subprocess.CompletedProcess([], 0, "invalid JSON", "")):
            with self.assertRaises(release.ApiError):
                release.api("test/path")

    def test_workflow_file_pins_survive_display_name_changes(self):
        for workflow, job in release.CHECKS.values():
            self.assertTrue((ROOT / ".github/workflows" / workflow).is_file(), f"Update CHECKS for renamed workflow {workflow}")
        # Workflow display names do not enter the API path or trust check.
        with patch.dict(self.run, {"name": "Renamed Android verification"}):
            self.assertEqual(self.verify(), self.run["html_url"])

    def test_bump_chain_requires_the_source_change_checks(self):
        with tempfile.TemporaryDirectory() as directory:
            def git(*args):
                return subprocess.check_output(["git", "-C", directory, *args], text=True).strip()
            def commit(message):
                git("add", ".")
                git("-c", "user.name=Test", "-c", "user.email=test@example.invalid", "commit", "-qm", message)
                return git("rev-parse", "HEAD")
            git("init", "-q")
            root = Path(directory)
            (root / "gradle.properties").write_text("appVersion=1.0.0\norg.gradle.caching=true\n")
            commit("base")
            (root / "androidApp").mkdir()
            (root / "androidApp/Player.kt").write_text("code")
            source = commit("fix")
            (root / "gradle.properties").write_text("appVersion=1.0.1\norg.gradle.caching=true\n")
            commit("version")
            (root / "docs").mkdir()
            (root / "docs/changelog.md").write_text("release notes")
            head = commit("notes")
            with chdir(directory):
                self.assertEqual(release.source_commit(head), source)
                selector = subprocess.run([sys.executable, str(ROOT / ".github/scripts/ci_paths.py"), "--base", source, "--head", head], capture_output=True, text=True)
                self.assertEqual(selector.returncode, 0)
                self.assertIn("android=false", selector.stdout)
                self.assertIn("repository=false", selector.stdout)
                (root / "gradle.properties").write_text("appVersion=1.0.1\norg.gradle.caching=false\n")
                config = commit("build configuration")
                self.assertFalse(release.metadata_only(head, config))
                self.assertEqual(release.source_commit(config), config)
                git("-c", "user.name=Test", "-c", "user.email=test@example.invalid", "commit", "-q", "--allow-empty", "-m", "empty")
                empty = git("rev-parse", "HEAD")
                self.assertFalse(release.metadata_only(config, empty))
                self.assertEqual(release.source_commit(empty), empty)
                git("reset", "-q", "--hard", config)
                gh = root / "gh"
                gh.write_text(textwrap.dedent(f'''\
                    #!{sys.executable}
                    import json, os, sys
                    path = sys.argv[-1]
                    if os.environ.get('API_ERROR'):
                        sys.exit(1)
                    if '/workflows/' in path:
                        runs = []
                        if 'ci.yml' in path and 'head_sha={source}' in path:
                            runs = [dict(id=12, head_sha='{source}', head_branch='main', event='push',
                                         path='.github/workflows/ci.yml', run_number=7,
                                         status='completed', conclusion='failure' if os.environ.get('CHECK_FAILED') else 'success',
                                         html_url='https://github.com/test/run/12')]
                        print(json.dumps([dict(workflow_runs=runs)]))
                    elif '/jobs?' in path:
                        print(json.dumps([dict(jobs=[dict(name='Android / APK', conclusion='success',
                            check_run_url='https://api.github.com/repos/test/repo/check-runs/42',
                            steps=[dict(name='Test Android string generation', conclusion='success')]),
                            dict(name='Select checks and repository checks', conclusion='success',
                            check_run_url='https://api.github.com/repos/test/repo/check-runs/43')])]))
                    else:
                        print(json.dumps([dict(head_sha='{source}', status='completed', conclusion='success', app=dict(slug='github-actions'))]))
                    '''))
                gh.chmod(0o755)
                for flag in (None, "CHECK_FAILED", "API_ERROR"):
                    env = {**os.environ, "GITHUB_SHA": head, "GITHUB_REPOSITORY": "test/repo", "PATH": f"{root}:{os.environ['PATH']}"}
                    if flag:
                        env[flag] = "1"
                    result = subprocess.run([sys.executable, str(ROOT / ".github/scripts/release_verification.py")], capture_output=True, text=True, env=env)
                    self.assertEqual(result.returncode, 0 if flag is None else 1, result.stderr)
                    self.assertIn(f"reused from {source}" if flag is None else "Release blocked before packaging", result.stdout + result.stderr)


if __name__ == "__main__":
    unittest.main()
