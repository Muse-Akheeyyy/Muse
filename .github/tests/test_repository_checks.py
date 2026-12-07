"""Ensure edits to repository checks and their tooling inputs trigger verification."""

from pathlib import Path
import re
import sys
import unittest

WORKFLOW = Path(__file__).resolve().parents[1] / 'workflows/ci.yml'
sys.path.insert(0, str(WORKFLOW.parents[1] / 'scripts'))
from ci_paths import classify


class RepositoryChecksTest(unittest.TestCase):
    def test_packaging_entry_points_are_manual_only(self):
        workflow = (WORKFLOW.parent / 'build-android.yml').read_text()
        events = workflow.split('on:\n', 1)[1].split('\nconcurrency:', 1)[0]
        self.assertIn('  workflow_dispatch:', events)
        self.assertNotRegex(events, r'(?m)^  (push|pull_request):')
        self.assertNotIn('uses: ./.github/actions/ci-changes', workflow)
        self.assertIn('python3 scripts/check_translation_mechanics.py', WORKFLOW.read_text())

    def test_android_generator_changes_trigger_its_check(self):
        workflow = WORKFLOW.read_text()
        for event in ('push', 'pull_request'):
            block = re.search(rf'(?ms)^  {event}:\n(.*?)(?=^  \w|^\w|\Z)', workflow)[1]
            self.assertNotIn("paths:", block)
            for path in ('androidApp/build.gradle.kts', 'scripts/test_generate_android_strings.py'):
                self.assertTrue(classify([path])["android"], path)
        reusable = (WORKFLOW.parent / 'reusable-android-build.yml').read_text()
        self.assertIn('run: python3 scripts/test_generate_android_strings.py', reusable)

    def test_checks_and_tooling_inputs_trigger_both_events(self):
        workflow = WORKFLOW.read_text()
        commands = set(re.findall(r'^          python3 (\S+)\s*$', workflow, re.MULTILINE))
        self.assertIn('scripts/check_translation_mechanics.py', commands)
        self.assertIn('scripts/test_translation_mechanics.py', commands)
        self.assertIn('python3 -m unittest discover -s .github/tests', workflow)
        inputs = commands | {
            'shared/src/commonMain/composeResources/values/strings.xml',
            'shared/src/commonMain/composeResources/values-b+hi+Latn/strings.xml',
            '.githooks/pre-commit',
            '.githooks/commit-msg',
        }
        for event in ('push', 'pull_request'):
            block = re.search(rf'(?ms)^  {event}:\n(.*?)(?=^  \w|^\w|\Z)', workflow)[1]
            self.assertNotIn("paths:", block)
            for path in inputs:
                with self.subTest(event=event, path=path):
                    self.assertTrue(classify([path])["repository"], path)

    def test_pruned_platform_paths_stay_deleted(self):
        root = WORKFLOW.parents[1]
        for line in (root / 'branding/prune.txt').read_text().splitlines():
            path = line.strip()
            if not path or path.startswith('#'):
                continue
            with self.subTest(path=path):
                self.assertFalse((root / path.rstrip('/')).exists(), path)


if __name__ == '__main__':
    unittest.main()
