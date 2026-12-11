# Muse vs upstream Metrolist - sync audit (2026-12-03)

- Upstream: MetrolistGroup/Metrolist `c2c2d5cf7` (2026-12-03)
- Muse: Muse-Akheeyyy/Muse `origin/main` `ec2d6a2f4` (PRs #13-#23 merged)
- Source: `Upstream:` trailers, preserved PR numbers/subjects, and added-line content checks

## Unported upstream commits: 95

### 2026-11-30 (16)

- `c99ff6122` test(import): provide source title in playlist input fixture
- `ac17b0bc8` fix(library): localize local playlist authors when rendered
- `744d4657e` refactor(api): share browse section-list traversal
- `2e6f45326` refactor(reporting): share Sentry scrubbing and playback capture
- `0f2150ec3` refactor(lyrics): share the Android lyrics menu
- `a7b98c7ab` refactor(android): remove shared model forwarding members
- `70cae0e45` refactor(ios): remove unused cast discovery implementation
- `2b4f530e8` refactor(account): remove unused account model and SQL
- `9edbe1cd8` refactor(friends): remove unused view models and helpers
- `2e4546851` fix(desktop): localize liked songs before home initialization
- `fa8ca4755` fix(import): share playlist input preparation across platforms
- `b71f8972b` fix(artwork): share sizing and response validation across JVM apps
- `99e052e08` fix(playback): share the final persistence wait deadline
- `d630a9e3d` fix(device-connect): reject stale transfer-back sessions
- `6078ded7e` fix(about): update contributor grouping
- `8022eae00` perf(lyrics): pace desktop lyrics animations to the 16 ms position grid

### 2026-12-01 (31)

- `c7924a6ee` feat(desktop): add title bar back and forward buttons
- `cba5149e8` feat(theme): default to an artwork-driven dynamic palette
- `bc96a59c2` fix(desktop): honor libsecret's selected credential backend (#5590)
- `f95782fbf` fix(listen-together): finish host publications before observing changes (#5602)
- `09742aabc` fix(backup): validate restored database schema on Android and desktop (#5603)
- `d579bd84d` build(desktop): cache minimal FFmpeg natives (#5581)
- `deca5d4d1` perf(desktop): suspend idle logging, credential and presence work (#5576)
- `c1b1a2e8c` perf(desktop): defer startup maintenance and reduce database observations (#5587)
- `e6d8358ba` perf(lyrics): reduce per-frame rendering work (#5589)
- `33cd17a46` perf(desktop): avoid unused animated artwork lookups (#5588)
- `1610299d9` perf(desktop): reduce video frame buffer memory (#5586)
- `733e2985e` fix(widget): show track info in single-row music widgets (#5512)
- `4b0e1f429` feat(desktop): output Linux audio through PipeWire (#5583)
- `7d49e502a` fix(desktop): use integer Xwayland buffer scale on GNOME fractional scaling (#5460)
- `a1a637e5b` feat(ui): Dynamic icon on Mac, just like on Windows (#5519)
- `8fdd73e83` perf(desktop): cache queue presentation and split position updates (#5577)
- `01f9e3986` fix(ui): avoid repeating Log out thrice in confirmation dialogs (#5536)
- `4fb795929` perf(desktop): stop polling paused video and idle windows (#5582)
- `9dbd119eb` perf(desktop): align native Skiko GPU cache budgets (#5578)
- `18bdcce2a` feat(desktop): add portable mode
- `24ffbe380` fix(lyrics): update glyphmind to 0.1.1 for hitori and futari (#5564)
- `da3a3bb78` revert(android): keep readable class names in release builds
- `2dc82b194` build(desktop-native): embed only the target platform's native libraries (#5558)
- `afa9372fd` build(android): enable R8 obfuscation
- `f7e8492d9` fix(artwork): restore local custom playlist covers (#5543)
- `0a00caa03` fix(i18n): restore the playlist count in the Russian import notice
- `105e0c1f1` ci(strings): allow locale keys that the base catalog removed
- `cab4b125a` feat(icons): replace alternate app icons with the V2 set
- `8066b4ee5` feat(lyrics): prioritize word-synced automatic lookup (#5542)
- `6167b911f` fix(wrapped): start home card on December 3 (#5541)
- `991a8be34` feat(account): copy support summary from account popup version (#5540)

### 2026-12-02 (41)

- `8341c50f6` feat: improve player artwork swipe carousel (#5384)
- `fe6a3ebdf` fix(desktop): match context menu colors to mobile
- `c6c844753` fix(android): preserve system equalizer across track changes (#5659)
- `54b2e620f` chore: update contributor title for consistency
- `365de107f` fix(discord): retain paused and browsing presence (#5658)
- `3b8e05bff` feat(wrapped): show peak hour as an hourly bar chart (#5653)
- `f457ff8b6` fix(android): align Car lights with integration settings (#5649)
- `acaba8420` feat(icons): update gradient icons and add train icons (#5647)
- `c5d1e2642` fix(desktop): center home filter chips
- `05d311426` feat(player): customize bottom button order and visibility (#5601)
- `0a8985861` fix(player): show artist names for songs with several artists (#5526)
- `033a969ef` fix(ffmpeg): bump dav1d to 1.5.5 for MSVC 14.52 (#5632)
- `cc981a1f8` fix(ios): crossfade into suggested tracks (#5441)
- `43b35e4ec` feat(ui): Taskbar progress (#5511)
- `0fd556eb7` feat(library): show the listening history button on the Library tab (#5600)
- `6363b3c5c` fix(playback): fill playback captures in the stream's range chunks (#5595)
- `96192828a` fix(ui): keep the floating top bar title on one line (#5625)
- `27f8c3d23` fix(library): open the new playlist menu above its button (#5624)
- `68639d900` fix(desktop): let the update snackbar time out and be dismissed (#5643)
- `e3d5d934d` feat(appearance): add multiline song titles setting (#5192)
- `4f10efb56` feat(wrapped): add peak hour, streak and biggest day chapters (#5639)
- `fd3876fa8` feat(lyrics): prepare downloaded Glyphmind language data (#5638)
- `d2415f15b` feat(ui): use Material 3 scroll fields in the sleep timer (#5636)
- `fd5fa58f0` docs(readme): credit Greptile for pull request reviews
- `9c9b2bd31` fix(icons): restore the original Metromallow app icon (#5629)
- `a8d2764d4` fix(desktop): pass a file URI to the native tray (#5628)
- `4957617b1` fix(desktop): preserve pending downloads across restarts (#5594)
- `bce8fabe9` perf(desktop): suspend covered visuals and cap decorative motion (#5584)
- `c15b27165` fix(widget): handle unavailable app widget service (#5605)
- `0c7c2bd4e` fix(desktop): isolate tray from native theme detection (#5604)
- `39ab42755` fix(desktop): restore lyrics editor back arrow clicks (#5592)
- `d0f1d41f7` fix(android): omit unused album gallery from saved navigation (#5620)
- `2e4849460` refactor(state): expose shared service state through StateFlow (#5611)
- `5507ef646` perf(desktop): stop idle polling loops from waking the app (#5613)
- `30860a76b` fix(playlists): retain visitor context during pagination (#5598)
- `935a59316` fix(android): tolerate denied recognition tile refreshes (#5608)
- `035acc9b4` fix(android): handle unavailable system activities (#5606)
- `c604b0861` ci(ffmpeg): cache minimal desktop natives in Actions cache (#5612)
- `abc1bdad4` fix(desktop): use scaled Xcursor size on Wayland fractional scaling (#5570)
- `dc179138f` fix(updates): surface install status and launch prompt in foreground task (#5453)
- `a4ad14a81` fix(lyrics): send x-opencode-session header for OpenCode Go requests (#5514)

### 2026-12-03 (7)

- `c2c2d5cf7` feat: style wrapped cookie share logo
- `9514efcb8` fix: correct lyrics fullscreen controls
- `06378e863` fix(i18n): preserve import provider placeholders
- `970b40a93` fix(playlist): keep YouTube playlist adds made offline and send them later (#5178)
- `59833fc76` feat(statistics): add clipped galleries and collapsing header (#5667)
- `9c599dccd` fix(ui): cap fling distance in item galleries (#5666)
- `494e026ed` fix(desktop): keep PipeWire audio off the runtime loop (#5660)

Notes: `9aaf8fc49` (deps/toolchain #5510) is already applied in Muse;
app icons, about/contributor text, README credit and the seasonal Wrapped card are
brand/seasonal items that may be skipped deliberately.
