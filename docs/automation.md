# Automation

GitHub Actions runs the upstream sync that would otherwise need the maintainer's
machine.

## Sync Upstream

`sync-upstream.yml` is dispatched by hand. It runs `scripts/sync-upstream.sh` on
`ubuntu-latest`, which merges `upstream/main` and re-applies the branding.

- Its first step counts the commits `main` is missing and writes the compare link to
  the run summary, so the job is also a quick way to see how far behind the fork is.
- A clean merge is pushed to `sync/upstream` and opened as a pull request. The branch
  name is fixed, so a later sync updates the same pull request instead of leaving a
  dated branch behind. That push uses a personal access token instead of the default
  `GITHUB_TOKEN`, because `GITHUB_TOKEN` does not start CI on the branch it pushes.
- Exit code 3 (conflict), 4 (branding drift) or 5 (dirty tree) opens or updates a
  `chore(sync):` issue with the tail of the merge log. Nothing is pushed; the conflict
  is resolved locally.

Merging the pull request stays manual, and releases are unchanged. Running
`scripts/sync-upstream.sh` on the maintainer's machine still works and behaves the same.

## Secrets

| Secret | Purpose |
| --- | --- |
| `SYNC_TOKEN` | Fine-grained token on `Muse-Akheeyyy/Muse` with Contents, Pull requests, Actions, Issues and Workflows set to read and write |

`SYNC_TOKEN` needs the Workflows permission because an upstream merge can touch
`.github/workflows/*`, and GitHub rejects a push that does so without it.

To rotate, create a replacement token and run `gh secret set SYNC_TOKEN`. Revoking a
token without replacing it stops the sync at the push step; the merge itself fails first
with a clear message.
