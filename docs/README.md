# Contributing to Muse

To install the app, read the [Android installation guide](install/README.md).

Start with [development.md](development.md) to build the app and find the code for your change. Then run the relevant [checks](checks.md). The code is the reference for app behavior; these pages cover build setup, platform requirements and constraints that the code does not show. Read [strings.md](strings.md) when adding UI text or changing translations.

Contributor rules are in [AGENTS.md](../AGENTS.md). The account map — repositories, the
upstream fork, workflows and how to check current state — is [project.md](project.md).
How upstream updates were ported by hand before the sync script is in
[history](history/README.md).

## References for specific changes

Read these when working on the corresponding feature. They are not prerequisites for a first contribution.

| Area | Reference |
| --- | --- |
| Artwork, animated covers and system colors | [Rendering](rendering.md) |
| Media menus, action ownership and platform differences | [Media menus](media-menus.md) |
| YouTube integration and pagination | [InnerTube](innertube.md) |
| Cache, downloads and storage safety | [Audio caching](audio-cache.md) |
| Crash recovery, saved reports and downgrade safety | [Crash recovery](crash-recovery.md) |
| Offline mode and guards for network code | [Offline mode](offline-mode.md) |
| Android service binding and startup | [Android startup](android-startup.md) |
| Android TV detection and remote-control focus | [Android TV](android-tv.md) |
| Device pairing and remote playback | [Device Connect](device-connect.md) |
| Script and AI assistant access, JSON endpoints and the MCP adapter | [Remote API](remote-api.md) |
| Shared rooms, codecs and invitation links | [Listen Together](listen-together.md) |
| Lyrics translation models and their monthly update | [AI translation models](ai-translation-models.md) |
| Playback failures and automatic error skipping | [Playback errors](playback.md) |
| Mix beat model and its file format | [Mix model](mix-model.md) |
| Audio processing and equalizer profiles | [Audio processing](audio-processing.md) |
| Sendspin speakers and Music Assistant | [Sendspin](sendspin.md) |

## Release and CI

- [Releasing](releasing.md) covers version changes and stable releases.
- [Automation](automation.md) covers the upstream sync workflow.
- [Build performance](build-performance.md) covers release build bottlenecks, caching and compiler settings.
- [Dependency updates](dependencies.md) records compatibility holds and upstream build warnings.
- [Running without kotlin-reflect](kotlin-reflect.md) lists restrictions on the embedded server.
- [Test fixtures](test-fixtures.md) records provenance and regeneration commands.
- [Romanization and language detection](romanization.md) covers glyphmind, dictionary downloads and local translation decisions.
- [Translation attribution](translation-attribution.md) records imported translation credits and revisions.
- [Local helper scripts](../scripts/local/README.md) are optional Windows helpers for the
  maintainer's workspace; CI never runs them.

Stable release history is in [changelog.md](changelog.md).
