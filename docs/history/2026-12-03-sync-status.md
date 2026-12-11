# Muse vs upstream Metrolist — sync status after PR #25

- Upstream head: `c2c2d5cf7` (2026-12-03)
- Muse base: `ec2d6a2f4` + PR #25 (`sync/upstream-2026-12-03`, 49 commits)

PR #25 ports the low-risk fixes and self-contained changes. Every ported commit carries
an `Upstream: MetrolistGroup/Metrolist@<sha>` trailer.

## Outstanding after PR #25: 46 upstream commits

16 of the 95 gaps found on 2026-12-03 are already covered by earlier PRs (#14 deps,
#15 #5505, #16 #5518) or by PR #25.
### A. Needs manual conflict resolution (28)

These conflicts come from Muse-only branding, newer Muse refactors, or renamed paths. Each needs a hand-merged patch.

- `59833fc76` 2026-12-03 — feat(statistics): add clipped galleries and collapsing header (#5667)
- `8341c50f6` 2026-12-02 — feat: improve player artwork swipe carousel (#5384)
- `365de107f` 2026-12-02 — fix(discord): retain paused and browsing presence (#5658)
- `3b8e05bff` 2026-12-02 — feat(wrapped): show peak hour as an hourly bar chart (#5653)
- `f457ff8b6` 2026-12-02 — fix(android): align Car lights with integration settings (#5649)
- `43b35e4ec` 2026-12-02 — feat(ui): Taskbar progress (#5511)
- `e3d5d934d` 2026-12-02 — feat(appearance): add multiline song titles setting (#5192)
- `fd3876fa8` 2026-12-02 — feat(lyrics): prepare downloaded Glyphmind language data (#5638)
- `bce8fabe9` 2026-12-02 — perf(desktop): suspend covered visuals and cap decorative motion (#5584)
- `5507ef646` 2026-12-02 — perf(desktop): stop idle polling loops from waking the app (#5613)
- `30860a76b` 2026-12-02 — fix(playlists): retain visitor context during pagination (#5598)
- `09742aabc` 2026-12-01 — fix(backup): validate restored database schema on Android and desktop (#5603)
- `deca5d4d1` 2026-12-01 — perf(desktop): suspend idle logging, credential and presence work (#5576)
- `c1b1a2e8c` 2026-12-01 — perf(desktop): defer startup maintenance and reduce database observations (#5587)
- `dc179138f` 2026-12-02 — fix(updates): surface install status and launch prompt in foreground task (#5453)
- `a4ad14a81` 2026-12-02 — fix(lyrics): send x-opencode-session header for OpenCode Go requests (#5514)
- `7d49e502a` 2026-12-01 — fix(desktop): use integer Xwayland buffer scale on GNOME fractional scaling (#5460)
- `18bdcce2a` 2026-12-01 — feat(desktop): add portable mode
- `0a00caa03` 2026-12-01 — fix(i18n): restore the playlist count in the Russian import notice
- `105e0c1f1` 2026-12-01 — ci(strings): allow locale keys that the base catalog removed
- `6167b911f` 2026-12-01 — fix(wrapped): start home card on December 3 (#5541)
- `c99ff6122` 2026-11-30 — test(import): provide source title in playlist input fixture
- `ac17b0bc8` 2026-11-30 — fix(library): localize local playlist authors when rendered
- `2e6f45326` 2026-11-30 — refactor(reporting): share Sentry scrubbing and playback capture
- `a7b98c7ab` 2026-11-30 — refactor(android): remove shared model forwarding members
- `70cae0e45` 2026-11-30 — refactor(ios): remove unused cast discovery implementation
- `2e4546851` 2026-11-30 — fix(desktop): localize liked songs before home initialization
- `fa8ca4755` 2026-11-30 — fix(import): share playlist input preparation across platforms

### B. Deferred feature / infrastructure work (10)

Large or platform-specific changes kept out of the first batch: offline playlist adds (DB migration), PipeWire, shared state refactor, FFmpeg native build scripts.

- `970b40a93` 2026-12-03 — fix(playlist): keep YouTube playlist adds made offline and send them later (#5178)
- `494e026ed` 2026-12-03 — fix(desktop): keep PipeWire audio off the runtime loop (#5660)
- `033a969ef` 2026-12-02 — fix(ffmpeg): bump dav1d to 1.5.5 for MSVC 14.52 (#5632)
- `2e4849460` 2026-12-02 — refactor(state): expose shared service state through StateFlow (#5611)
- `c604b0861` 2026-12-02 — ci(ffmpeg): cache minimal desktop natives in Actions cache (#5612)
- `d579bd84d` 2026-12-01 — build(desktop): cache minimal FFmpeg natives (#5581)
- `4b0e1f429` 2026-12-01 — feat(desktop): output Linux audio through PipeWire (#5583)
- `da3a3bb78` 2026-12-01 — revert(android): keep readable class names in release builds
- `2dc82b194` 2026-12-01 — build(desktop-native): embed only the target platform's native libraries (#5558)
- `afa9372fd` 2026-12-01 — build(android): enable R8 obfuscation

### C. Brand and seasonal decisions (8)

App icon sets, contributor/README credits, and the Wrapped seasonal card. Port only if the fork wants to carry them.

- `c2c2d5cf7` 2026-12-03 — feat: style wrapped cookie share logo
- `54b2e620f` 2026-12-02 — chore: update contributor title for consistency
- `acaba8420` 2026-12-02 — feat(icons): update gradient icons and add train icons (#5647)
- `fd5fa58f0` 2026-12-02 — docs(readme): credit Greptile for pull request reviews
- `9c9b2bd31` 2026-12-02 — fix(icons): restore the original Metromallow app icon (#5629)
- `a1a637e5b` 2026-12-01 — feat(ui): Dynamic icon on Mac, just like on Windows (#5519)
- `cab4b125a` 2026-12-01 — feat(icons): replace alternate app icons with the V2 set
- `6078ded7e` 2026-11-30 — fix(about): update contributor grouping

## Notes

- `0a00caa03` (Russian import notice) is already equivalent in the Muse catalog.
- `25a86237b` (#5518) and `9aaf8fc49` (#5510) were ported earlier as PR #16 and PR #14.
- The 19 commits dated 2026-11-28/29 are in Muse from PR #13; upstream rewrote their SHAs, so they only match by subject.
- Local `main` is still behind `origin/main` and should be fast-forwarded before the next batch.
