# Project map

Muse is a rebranded fork of [Metrolist](https://github.com/MetrolistGroup/Metrolist), a
YouTube Music client. This page is the map of the account: which repositories exist, how
Muse stays in sync with upstream, what CI runs, and how to find the current state without
the maintainer's machine.

## Read order

1. [AGENTS.md](../AGENTS.md) — the contributor rules. They apply to every edit.
2. [development.md](development.md) — toolchain, checkout setup and the code map.
3. This page — the account and its automation.
4. [docs/README.md](README.md) — the reference for the area you are changing.

## Relationship to upstream

Muse ships Android only. Upstream also builds desktop and iOS apps; the fork deletes that
surface after every merge.

- `main` descends from `upstream/main`, so updates are ordinary merges. Muse's history from
  1.0.2 is on `legacy/muse-2026-12-06`; the rebrand and release history before it is on
  `legacy/muse-pre-1.0.2`.
- `scripts/sync-upstream.sh` merges upstream, renames packages, restores the brand strings
  and copies the branding overlay. It exits 3 when a file changed on both sides and 4 on
  branding drift instead of guessing.
- [branding/README.md](../branding/README.md) owns everything that makes the fork look
  different: `strings.txt`, `keep-ours.txt`, `delete.txt`, `prune.txt` and `overlay/`.
  Change branding through `scripts/save-branding.sh`, never by editing a synced file alone.

## Repositories

Public repositories are visible to anyone. The private ones need access from the owner.

| Repository | Access | Purpose |
| --- | --- | --- |
| [`Muse-Akheeyyy/Muse`](https://github.com/Muse-Akheeyyy/Muse) | public | The app. Sources, docs, CI and releases. |
| [`Muse-Akheeyyy/muse-site`](https://github.com/Muse-Akheeyyy/muse-site) | public | Website at [muse-akheeyyy.pages.dev](https://muse-akheeyyy.pages.dev). |
| [`Muse-Akheeyyy/.github`](https://github.com/Muse-Akheeyyy/.github) | public | The account profile README. |
| `Muse-Akheeyyy/muse-ops` | private | Telegram assistant: a Cloudflare Worker plus an optional agent runner workflow. Answers questions about Muse and dispatches its workflows. Holds no write credential to the app repository. |
| `Muse-Akheeyyy/muse-signing` | private | Encrypted backup of the Android release keystore. See [releasing.md](releasing.md). |

Upstream repositories that matter here:

| Repository | Role |
| --- | --- |
| `MetrolistGroup/Metrolist` | Merge source for `main`. |
| `MetrolistGroup/innertubex` | InnerTube client, consumed as a hosted dependency pinned by `innerTubeXVersion` in `gradle.properties`. No source checkout needed. |
| `MetrolistGroup/metroproto` | Listen Together protobuf schema, a submodule. Do not modify it from this repository. |

The rest of the upstream organization (metroserver, quackjs, faraday, metrosite, metrobot,
MetrolistManager, metrolist-coverart-lib, homebrew-tap) is unrelated to building Muse.

## Workflows

| Workflow | Trigger | What it does |
| --- | --- | --- |
| [CI](../.github/workflows/ci.yml) | push, pull request | Android and desktop checks, lint and the strings tooling. This is the only verification. |
| [Build Android](../.github/workflows/build-android.yml) | manual, `variant` input | Builds the APK and uploads it as an artifact for device testing. Release variants require signing secrets. |
| [Release](../.github/workflows/release.yml) | `v*.*.*` tag, manual | Builds, signs, verifies and publishes `Muse.apk` with the changelog notes. See [releasing.md](releasing.md). |
| [Sync Upstream](../.github/workflows/sync-upstream.yml) | manual | Runs `scripts/sync-upstream.sh` and opens the sync pull request, or an issue when the merge stops. See [automation.md](automation.md). |
| [PR AI disclosure](../.github/workflows/pr-ai-disclosure.yml) | pull request | Comments when the body has no `AI usage:` line. |
| [Reporter labels](../.github/workflows/reporter-labels.yml) | issue comment | Applies labels requested in a reporter comment. |
| [Reusable Android Build](../.github/workflows/reusable-android-build.yml) | called by other workflows | Shared Android build steps. |

Secrets are documented where they are used: `SYNC_TOKEN` in [automation.md](automation.md),
the signing secrets in [releasing.md](releasing.md). Never paste a secret value into a
document, issue or pull request.

## Finding the current state

No document tracks what is in flight, because it would be stale within a day. Ask GitHub:

```sh
gh pr list --repo Muse-Akheeyyy/Muse --state open
gh run list --repo Muse-Akheeyyy/Muse --limit 10
gh release list --repo Muse-Akheeyyy/Muse
```

The **Sync Upstream** run summary prints the upstream compare link and how many commits
`main` is behind, so it doubles as the fork-lag check.

## Builds run on GitHub

The maintainer's machine edits code and runs git only. Do not run Gradle, Android lint,
unit tests or any packaging task locally; the only allowed local command on changed Kotlin
is `ktlint --format`. Push a branch, watch CI, and dispatch **Build Android** for a device
APK. The full rule is in [Builds run on GitHub](../AGENTS.md#builds-run-on-github).
