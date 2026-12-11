## Metrolist upstream sync summary (19 commits)

**Branch**: `sync/upstream-2026-11-29` (new PR #13)
**Upstream base**: `f14cbf8bc` (chore: sync Metrolist through 27 Nov 2026)
**Upstream head**: `647341ac5` (feat(androidAuto): add search song playback mode setting)
**Date**: 2026-11-29

### Features applied (4)
1. `feat(androidAuto)`: add search song playback mode setting (#4853) — play queue / single song / radio
2. `feat(lyrics)`: option to show the active lyric above the artwork (#5464)
3. `feat(lyrics)`: add setting to always show background vocals (#5435)
4. `feat(desktop)`: show synced lyrics in the miniplayer (#5386)

### Fixes applied (15)
- Cast: hold CPU and Wi-Fi wake locks during cast playback (#5466)
- Backup: isolate concurrent imports (#5372)
- Android: sync YouTube history when loading statistics (#5437)
- Lyrics: skip AI translation without provider credentials (#5425); accept LRCLIB candidates that only have a Lyricsfile (#5431)
- UI: skip redundant swipe toast when removing playlist songs (#5478); add Start radio to remaining song menus (#5414)
- YouTube: rethrow cancellation in page-bound PO token polling (#5430)
- Desktop: register Linux D-Bus and ShellFolder metadata for file picker (#5409); sync playbackDuration before currentTrack changes (#5422); skip shared WebView2 cleanup when cancelling Windows login (#5423); rethrow cancellation in font manager (#5428); match storage and devtools search terms to platforms (#5429)
- iOS: keep the prepared track during crossfade (#5440)

### Manual resolutions
- `MetrolistSettingsRegistry.kt`: re-grouped storage/devtools label list to fork's structure
- Linux `reachability-metadata.json`: added D-Bus registrations from upstream #5459 (additive only)
- `PrismBackupImportTest.kt`: import block re-sorted for rebranded package root
- `MusicService.kt`: removed unused `ContentHints` import

### Branding
Wakelock tags (`Metrolist:CastPlayback`, `Metrolist:PlaybackBenchmark`), XDG cache paths (`metrolist.db`, `metrolist/foreign-import`) and `metrolist.db` filename retain upstream values — matching existing fork conventions.

### Formatting
`ktlint --format` applied to all changed Kotlin files; clean `ktlint` check passed.

### PR
https://github.com/Muse-Akheeyyy/Muse/pull/13
