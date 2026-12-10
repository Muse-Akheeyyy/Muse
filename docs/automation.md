# Automation

GitHub Actions runs the parts of the release and sync routine that used to need the
maintainer's machine, and reports them on Telegram.

## Telegram notifications

`.github/actions/telegram-notify` posts a message and, when asked, one file to the chat
in `TELEGRAM_CHAT_ID`. The action skips itself when the secrets are empty, so forks and
pull requests from outside the repository are unaffected.

## Watch Upstream

`watch-upstream.yml` runs daily at 03:00 UTC and on demand. It fetches
`MetrolistGroup/Metrolist` and reports how many commits `main` is missing. It merges
nothing.

## Sync Upstream

`sync-upstream.yml` is dispatched by hand. It runs `scripts/sync-upstream.sh` on
`ubuntu-latest`, which merges `upstream/main` and re-applies the branding.

- A clean merge is pushed to `sync/upstream` and opened as a pull request, which
  reports the link. The branch name is fixed, so a later sync updates the same pull
  request instead of leaving a dated branch behind. That push uses a personal access
  token instead of the default `GITHUB_TOKEN`, because `GITHUB_TOKEN` does not start CI
  on the branch it pushes.
- Exit code 3 (conflict), 4 (branding drift) or 5 (dirty tree) opens or updates a
  `chore(sync):` issue with the tail of the merge log and reports it. Nothing is pushed;
  the conflict is resolved locally.

Merging the pull request stays manual, and releases are unchanged. Running
`scripts/sync-upstream.sh` on the maintainer's machine still works and behaves the same.

## Secrets

| Secret | Purpose |
| --- | --- |
| `SYNC_TOKEN` | Fine-grained token on `Muse-Akheeyyy/Muse` with Contents, Pull requests, Actions, Issues and Workflows set to read and write |
| `TELEGRAM_BOT_TOKEN` | Bot created with @BotFather |
| `TELEGRAM_CHAT_ID` | Chat that receives the messages |

`SYNC_TOKEN` needs the Workflows permission because an upstream merge can touch
`.github/workflows/*`, and GitHub rejects a push that does so without it.

To rotate, create a replacement token and run `gh secret set SYNC_TOKEN`. Revoking a
token without replacing it stops the sync at the push step; the merge itself fails first
with a clear message.
