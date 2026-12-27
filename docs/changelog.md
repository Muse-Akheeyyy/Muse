---v1.0.21
# 🎧 Muse 1.0.21
Synced with upstream through 27 December, with offline mode, collaborative playlists, steadier playback recovery and a faster player start.

## ✨ What's new
- 🛜 Offline mode keeps the app off mobile data, or off the internet entirely
- 👥 Collaborative playlists: share a playlist with an invite link and edit it together
- 🔀 Added songs play before the rest of the queue, shuffling spreads artists and albums out, and Mix now works in Liked songs
- 📱 Control playback, the queue, library and downloads from the local API, and play to Sendspin speakers
- ✍️ Import TTML lyrics files in the lyrics editor, and every artist with a saved song now appears on the Artists page

## 🐛 Fixes
- ⚡ Playback recovers from slow networks, stalled streams and cut-off downloads instead of stopping
- 🎚️ Volume keys keep working after muting with the screen off, and the player follows fullscreen rotation
- 📥 Backups can merge into your current library, and restored playlists no longer disappear
- 🛠️ Widget, import and URL parsing crashes fixed; downloads switch clients when YouTube cuts a stream off

---v1.0.20
# 🎧 Muse 1.0.20
Synced with upstream through 26 December, with Mix song blending, better playlist imports, smoother playback and a steadier queue.

## ✨ What's new
- 🎚️ Mix (beta) blends a playlist's songs beat-matched, with a transition editor — turn it on from the playlist header
- 📚 Open the full playlist editor, including the cover editor, straight from your library
- 🔁 Scrobbling shows every service on one page, with a single main switch
- 📥 Playlist imports wait out temporary YouTube search limits and finish more reliably, including Amazon Music links

## 🐛 Fixes
- ⚡ Smoother scrolling and playback with fewer dropped frames
- 🎛️ Queue bars hide while scrolling in landscape, and the queue sheet now sits below the status bar
- 📺 Casting seeks and volume updates are more reliable
- 🎚️ Lyrics buttons work in landscape, component heights adapt to large font sizes, and album or artist radio shows an error when it cannot play

---v1.0.19
# 🎧 Muse 1.0.19
Minor bug fixes and improvements following the 25 December update.

## 🐛 Fixes
- 🎨 Small fixes and polish throughout the app

---v1.0.18
# 🎧 Muse 1.0.18
Synced with upstream through 25 December, with smoother song swiping, better playlist imports, steadier playback and refreshed translations.

## ✨ What's new
- 👆 While swiping album artwork you can see the next song's info, with fewer visual glitches
- 🏠 Home title now shows the app name and logo
- 📥 Playlist imports tell different versions of a song apart (original, live, remix), so fewer wrong versions get imported
- 🌍 Translations refreshed across many languages
- 🎵 Signed-out songs can start playing without a PO token (low quality or no account), so playback starts faster

## 🐛 Fixes
- 🔁 Turning shuffle off puts queued songs back in their original order
- ✅ Unchecking a song in a YouTube Music playlist now actually removes it
- 📶 Playback prefetch sizes adapt to your connection speed, and crossfade works while linked to another device
- 🎚️ Progress sliders are smoother, the system seek bar stays visible while scrubbing, and right-to-left languages keep controls left-to-right
- 🎤 Song recognition no longer restarts listening when you return to the screen
- 📺 Pull-to-refresh is off on more TV screens

---v1.0.17
# 🎧 Muse 1.0.17
Synced with upstream through 24 December, with Spotify and Apple Music links in search, live typing suggestions, a redesigned crash screen, proper TV remote support and smoother playback.

## ✨ What's new
- 🔗 Paste a Spotify or Apple Music link into search to open the matching song; playlist links open the playlist importer (allow these domains in Android's link settings first)
- ⌨️ Search suggestions load while you type, without showing the text you typed
- 💥 Crash screens redesigned to match the app, with wallpaper colors on Android 12 and newer
- 📺 TV apps now work properly with a remote, including queue menus and focus restore
- 🔊 Sonos groups work across households, with group volume control and a clear message when UPnP is off

## 🐛 Fixes
- ⚡ Playback no longer recomposes and repaints the whole app every frame, so scrolling and the player stay smoother
- 🎨 Artwork with embedded color profiles is handled correctly on Android
- 📥 Spotify playlist imports retry temporary failures instead of stopping
- 🎛️ Devices sheet matches the app theme and content height, and the player collapse button shows when Cast is hidden
- 🔁 Stream recovery after SABR and 403 rejections is improved

---v1.0.16
# 🎧 Muse 1.0.16
Synced with upstream through 23 December, with a steadier queue screen, a working automatic-backup switch, refreshed Discord status and updated translations.

## ✨ What's new
- 🔄 Queue header and bottom toolbar stay visible while scrolling
- 💾 Automatic backup switch in Settings works correctly
- 🎚️ Lyrics timing slider follows your theme colors
- 🌍 Translations refreshed across many languages

## 🐛 Fixes
- 🎨 Player status bar icons match the expanded queue sheet
- 💬 Discord listening status updated and login tokens better protected

---v1.0.15
# 🎧 Muse 1.0.15
Synced with upstream through 22 December, with a new sleep timer, refreshed player controls, better lyrics and sound search, and reliability fixes.

## ✨ What's new
- ⏱️ Redesigned Material 3 sleep timer dialog
- 🎛️ Expressive morphing player and queue controls
- ↔️ Swipe to skip to the previous track instead of restarting the current one
- 🏠 Choose which sections appear on Home and reorder Speed Dial pins from item menus
- 🕘 Sort albums and playlists by recently played, tracks by playback history and downloads by duration
- 🔄 Crossfade switches to the incoming song when the fade starts
- 📱 Refresh-rate selection in Android settings
- 🎤 Lyrics AI translation uses one switch with recommended models, lyrics search checks every source in your saved order, and Limusic is available as a source
- 🎙️ Sound search matches tracks more reliably, with YouTube lookup status and a Search in Muse fallback
- 🚗 Android Auto search and queue support, with up to 10 pinned driving playlists
- 📥 Share backups from the Android share sheet
- 💾 Save podcasts and episodes while signed out, and mark episodes as played
- 🎧 Cast and DLNA improvements, including Sonos discovery and playback history counting
- 🎬 Video picture-in-picture has been removed

## 🐛 Fixes
- ▶️ Playback keeps retrying after network, stream and cache failures
- 🕒 Songs play even when the device clock is wrong
- 🎨 Loading placeholders stay visible and the shimmer is smooth
- 🏠 Home keeps loaded content and retries when a reload fails
- 🔎 Playlist search works, and playlists containing the current song appear first
- 📚 Downloaded filter groups albums and playlists and hides duplicate tracks
- 🎼 Import BitChord Replay backups and more database formats
- 🎵 YouTube Music library sync is improved, and saved songs stay liked after sign-out

---v1.0.14
# 🎧 Muse 1.0.14
Synced with upstream through 22 December, with a new sleep timer, refreshed player controls, better lyrics and sound search, and reliability fixes.

## ✨ What's new
- ⏱️ Redesigned Material 3 sleep timer dialog
- 🎛️ Expressive morphing player and queue controls
- ↔️ Swipe to skip to the previous track instead of restarting the current one
- 🏠 Choose which sections appear on Home and reorder Speed Dial pins from item menus
- 🕘 Sort albums and playlists by recently played, tracks by playback history and downloads by duration
- 🔄 Crossfade switches to the incoming song when the fade starts
- 📱 Refresh-rate selection in Android settings
- 🎤 Lyrics AI translation uses one switch with recommended models, lyrics search checks every source in your saved order, and Limusic is available as a source
- 🎙️ Sound search matches tracks more reliably, with YouTube lookup status and a Search in Muse fallback
- 🚗 Android Auto search and queue support, with up to 10 pinned driving playlists
- 📥 Share backups from the Android share sheet
- 💾 Save podcasts and episodes while signed out, and mark episodes as played
- 🎧 Cast and DLNA improvements, including Sonos discovery and playback history counting
- 🎬 Video picture-in-picture has been removed

## 🐛 Fixes
- ▶️ Playback keeps retrying after network, stream and cache failures
- 🕒 Songs play even when the device clock is wrong
- 🎨 Loading placeholders stay visible and the shimmer is smooth
- 🏠 Home keeps loaded content and retries when a reload fails
- 🔎 Playlist search works, and playlists containing the current song appear first
- 📚 Downloaded filter groups albums and playlists and hides duplicate tracks
- 🎼 Import BitChord Replay backups and more database formats
- 🎵 YouTube Music library sync is improved, and saved songs stay liked after sign-out

---v1.0.13
# 🎧 Muse 1.0.13
Synced with upstream through 22 December, with a new sleep timer, refreshed player controls, better lyrics and sound search, and reliability fixes.

## ✨ What's new
- ⏱️ Redesigned Material 3 sleep timer dialog
- 🎛️ Expressive morphing player and queue controls
- ↔️ Swipe to skip to the previous track instead of restarting the current one
- 🏠 Choose which sections appear on Home and reorder Speed Dial pins from item menus
- 🕘 Sort albums and playlists by recently played, tracks by playback history and downloads by duration
- 🔄 Crossfade switches to the incoming song when the fade starts
- 📱 Refresh-rate selection in Android settings
- 🎤 Lyrics AI translation uses one switch with recommended models, lyrics search checks every source in your saved order, and Limusic is available as a source
- 🎙️ Sound search matches tracks more reliably, with YouTube lookup status and a Search in Muse fallback
- 🚗 Android Auto search and queue support, with up to 10 pinned driving playlists
- 📥 Share backups from the Android share sheet
- 💾 Save podcasts and episodes while signed out, and mark episodes as played
- 🎧 Cast and DLNA improvements, including Sonos discovery and playback history counting
- 🎬 Video picture-in-picture has been removed

## 🐛 Fixes
- ▶️ Playback keeps retrying after network, stream and cache failures
- 🕒 Songs play even when the device clock is wrong
- 🎨 Loading placeholders stay visible and the shimmer is smooth
- 🏠 Home keeps loaded content and retries when a reload fails
- 🔎 Playlist search works, and playlists containing the current song appear first
- 📚 Downloaded filter groups albums and playlists and hides duplicate tracks
- 🎼 Import BitChord Replay backups and more database formats
- 🎵 YouTube Music library sync is improved, and saved songs stay liked after sign-out

---v1.0.12
# 🎧 Muse 1.0.12
Synced with upstream through 10 December, with library filters, one scrobbling page and faster playback.

## ✨ What's new
- 📚 Downloaded and Liked chips filter your library in place
- 🎧 Songs cache as they play, so the next track is already on the device
- 🎵 Last.fm, ListenBrainz, Sonosphere and teal.fm share one Scrobbling page
- 🔎 Search ignores accents, so "cafe" finds "café"
- ⬅️ The notification's Previous button can become Like
- ⏱️ The sleep timer wheel scrolls smoothly and is easier to grab

## 🐛 Fixes
- ▶️ Audio starts faster, with the upcoming tracks fetched ahead of time
- 🎬 Videos load quicker without preloading in the background
- 🖼️ Fullscreen lyrics work in landscape again
- ⬅️ Pages keep the system predictive-back animation
- 🎨 Player control colors, contrast and ripple sizes are consistent
- 🎼 Cached songs skip the video counterpart lookup
- ✨ AI lyrics translations are requested fresh instead of reused

---v1.0.11
# 🎧 Muse 1.0.11
Synced with upstream through 8 December, with new player, car and recognition options.

## ✨ What's new
- 🎛️ Monochrome player controls: white buttons in dark mode and black buttons in light mode
- 🚗 Driver-focused Android Auto screens with home sections and a full playback view
- 🎙️ Recognition can listen to the device's own audio instead of the microphone
- 📶 Listen Together accepts ws:// servers on your local network, with a warning before joining an unencrypted room
- 🔁 Repeat loops gaplessly through the player's native repeat
- 🖥️ The screen stays awake while a video plays

## 🐛 Fixes
- 🔉 Background audio stays audible on Android 17
- 💿 Opus audio libraries are no longer stripped from the APK
- 📊 Albums and artists open from your statistics
- ⬅️ Pages follow the system predictive-back animation
- 🎨 Player controls use the intended colors
- 🇰🇷 The Korean playlist import notice counts tracks again
- 🌍 Kurdish strings, plus refreshed Czech, French, Italian, Korean, Romanian, Russian, Spanish and Chinese translations

---v1.0.10
# 🎧 Muse 1.0.10
Synced with upstream through 5 December, with playback, download and library fixes.

## ✨ What's new
- 🕘 History sorting is now a single **Date listened** mode with an ascending/descending toggle
- 🏠 Speed Dial fills from your own shelves before recommendations
- 📊 The lifetime activity chart shows your full listening history
- 🎵 Dragging songs in a playlist scrolls the list at the edges
- 🌤️ The top bar fades between screens without moving the status bar
- 📺 DLNA casting sends artist, album and artwork

## 🐛 Fixes
- 🔁 Rejected streams and SABR attestation failures recover during playback and downloads
- 🍪 Cookie-only sign-ins resolve the account identity and keep likes, votes and custom ordering
- 📚 Library changes reload only the affected collections instead of the whole library
- 🎙️ The recognition service stops when you leave its screen with the back arrow
- 🖼️ Fixed a crash from recycled media-session artwork
- ⏱️ The sleep timer fade-out message no longer ends with a period

---v1.0.9
# Muse 1.0.9
Fixes the garbled punctuation that 1.0.8 showed across the interface.

## Fixes
- Ellipses, bullets, quotes, arrows and non-breaking spaces display correctly again

---v1.0.8
# Muse 1.0.8
✨ Synced with upstream through 4 December.

## What's new
- 🎧 Wrapped shows your Listening Age and ranks your top songs by listening time
- 🖼️ Smoother player artwork in landscape and fullscreen, using less memory
- 📚 Remove albums from your library and open crash logs from settings
- 📊 Fixed stats double-counting and missing uncredited artist videos
- ▶️ Playback resumes after a restart, and downloads survive a full disk
- 💻 Desktop gets optional taskbar playback progress
- 🎨 New installs start with the Tonal spot palette

---v1.0.7
# Muse 1.0.7
Syncs the app with upstream through 30 November.

## Highlights
- Dependency and toolchain updates, including Gradle 9.9.2 and Android Gradle Plugin 9.5.3
- Shared Skia code for desktop and iOS replaces duplicated platform implementations
- Navigation and pane layouts use Material 3 window breakpoints

---v1.0.6
# Muse 1.0.6
## Highlights
- New installs open the player with blurred artwork and the wavy seek bar

## Notes
- Existing installs keep their current player background and seek bar

---v1.0.5
# Muse 1.0.5
Syncs the app with upstream through 26 November.

## Highlights
- Library shelves animate layout and column transitions
- Home speed dial reshuffles on refresh, and signed-out YouTube Music shows the signed-out state instead of an empty feed
- Downloaded songs keep their artwork while offline
- Listen Together guests stay in sync and suggestions stay reliable
- Spotify Canvas lookups retry without an album match
- Manual lyrics sources render correctly in the settings column
- Audio focus is checked against the raw app-op mode
- Builds now require Java 25.0.5.1 (CVE-2026-114938)

---v1.0.4
# Muse 1.0.4
Syncs the app with upstream through 25 November.

## Highlights
- Statistics include Last.fm scrobbles
- New equalizer presets (Commute, Loudness, Pop, Electronic, Acoustic) with peak protection
- Downloads and Podcasts can be set as the default open tab
- Shizuku and root in-app updates, song.link sharing and a custom ListenBrainz server
- Swipe to remove from the queue, and Start radio from a single song or an album track
- YouTube captions can be turned off in the lyrics menu, and recent searches clear immediately
- Playback, queue, login, canvas and colour fixes, including keeping the queue after a paused notification is dismissed

---v1.0.3
# Muse 1.0.3
Third maintenance release.

## Highlights
- The About screen uses the new creator portrait

---v1.0.2
# Muse 1.0.2
Second maintenance release.

## Highlights
- The creator portrait on the About screen is centred in its avatar shape

---v1.0.1
# Muse 1.0.1
First maintenance release after the Muse launch.

## Highlights
- Lavender Leap is now the default icon, and the Original and Gradient icons are gone
- New installs start on the linear wavy seek bar
- Moods & Genres pages list the Songs shelf last, after playlists, videos and albums
- Update and share prompts point at the Muse site instead of a raw APK link
- The About screen shows the new creator portrait

## Notes
- Existing installs keep their current icon and slider choice

---v1.0.0
# First Muse release
Muse is an independent GPL-3.0 fork of Metrolist, rebuilt under its own application id, package and update channel.

## Highlights
- New Muse identity: launcher icon, About screen, desktop logo and app name
- Android, desktop and iOS sources moved to `io.github.museakheeyyy.muse`
- Share and deep links use `muse-akheeyyy.pages.dev` and the `muse://` scheme
- Website rewritten for Muse, with a privacy policy that matches this build

## Notes
- Installs alongside Metrolist; import a Metrolist backup to bring your library over
- No telemetry and no crash reporting; Last.fm scrobbling is not available in this build
- Upstream fixes from Metrolist are merged into future releases

---v14.2.0
# Android Auto, rebuilt
Search, a queue and openable pinned playlists in the car. Playback also starts faster and uses less battery.

## Highlights
- Android Auto search, queue and new car screens (@nyxiereal @Ugoyo @IdanHo @FireLion137)
- Redesigned Windows installer built with WinUI 3, for x64 and ARM64 (@nyxiereal)
- Faster playback start, lower battery use and whole-song caching on by default (@nyxiereal @toohiggh)
- iOS gets casting, Device Connect, every widget and iPhone Duo layouts (@nyxiereal @hehbveh @bryan08tw)
- Redesigned artist header, sleep timer and predictive back (@applxcake @nyxiereal @mayuur-naik)

## New features
- Downloaded and liked filters and new sort options in Library (@nyxiereal @mostafaalagamy)
- Sonosphere and teal.fm scrobbling (@nyxiereal)
- Opt-in API and MCP server to control Metrolist from other apps (@noelpatata)
- AI song detection also uses YouTube Music's AI-generated label (@nyxiereal)
- Neural app icons and an icon picker (@mostafaalagamy @toohiggh)
- Like button in place of Previous in Android media controls (@PrinceG16)
- Crossfade switches songs as the next one fades in (@hehbveh)
- Desktop Classic player layout and a resizable miniplayer with volume (@nyxiereal @7heMech @MolexAlex)

## Fixes
- Android audio no longer stalls, and plays in the background on Android 17 (@nyxiereal)
- Cast, DLNA and Sonos playback work again (@nyxiereal @RubeldiRubelda)
- More reliable downloads, lyrics sync and Discord Rich Presence (@nyxiereal @sahuadarsh0 @hilmoo)

New contributors: @bryan08tw (#5394), @ifritov-dev (#5682), @FreezWRLD (#5696), @RubeldiRubelda (#5777), @MolexAlex (#5781), @SyberHexen (#5796), @WillyJL (#5877), @shplack (#5902), @PrinceG16 (#5903), @alejandrovegab (#5924), @SnowSzn (#5951), @aph11 (#5963), @Cap-Rehan (#6033), @IdanHo (#6073), @malev1994 (#6128), @mumtazka (#6134), @7heMech (#6148), @Ugoyo (#6150) and @4LPH7 (#6213)

Full changelog: https://github.com/MetrolistGroup/Metrolist/compare/v14.1.0...v14.2.0

---v14.1.0
# Metrolist Wrapped is here
Share your Wrapped recaps on [Discord](https://dsc.gg/metrolist) or [r/metrolist](https://www.reddit.com/r/metrolist/).

## Highlights
- Metrolist Wrapped recaps your year with shareable cards (@nyxiereal @toohiggh @mostafaalagamy)
- Desktop apps launch much faster, use less CPU and memory and gain portable mode (@nyxiereal)
- Better layouts across screens, album-colored default themes and redesigned Android widgets (@nyxiereal @l6t9)
- iOS gets music videos, animated covers, a widget, Siri recognition and backup import (@kairosci @nyxiereal)

## New features
- Scheduled backups and Last.fm plays in Statistics (@kairosci @nyxiereal)
- Word-by-word lyrics, Kilo AI translation and desktop miniplayer lyrics (@nyxiereal @alfa-reza @hilmoo)
- Auto-resume on launch, full-song caching and root or Shizuku updates (@ImMALWARE @M3RT1N99 @nyxiereal)
- Playlist song suggestions, story share cards and updated app icons (@alfa-reza @kairosci @nyxiereal)

## Fixes
- Sped up Android startup and repaired YouTube sync (@nyxiereal @mostafaalagamy @Nerzouille @sahuadarsh0)
- Fixed Android audio, equalizer, Bluetooth and watch controls (@nyxiereal @rylydou @adrielGGmotion)
- Resolved Linux, macOS, download, casting, Listen Together and iOS bugs (@nyxiereal @mayuur-naik @hehbveh @kairosci @adrielGGmotion)

New contributors: @rylydou (#5113), @Revilo0509 (#5050), @ibrahim-iqbal (#5043), @alfa-reza (#4869), @noelpatata (#4813), @isyanpcr (#4923), @sahuadarsh0 (#5297), @M3RT1N99 (#5179), @Maseeek (#5197), @Ziyadisalive (#5334), @BadCmdName (#5363), @NumanLUAU (#5417), @hehbveh (#5440), @MetaPixxl (#5435), @toohiggh (#5431), @hilmoo (#5386), @xonha (#5464), @rifatno1 (#5536), @ImMALWARE (#5519), @En-drip (#5532), @ItsDeadlyProgrammer (#5525), @SDRRAUT (#5493), @SledgeSune (#5512), @SachinD6 (#5554), @Nerzouille (#5413) and @Massi03dev (#5192)

Full changelog: https://github.com/MetrolistGroup/Metrolist/compare/v14.0.1...v14.1.0

---v14.0.1
# Fixes after 14.0.0
Metrolist 14.0.1 fixes upgrades from 13.x, playback and desktop stability, and brings back several 13.x features.

## Highlights
- Restored gapless playback on Android (@nyxiereal)
- Recovered likes, saved albums, lyrics, downloads and cached audio lost when upgrading from 13.x (@nyxiereal)
- Added iOS 15 support (@nyxiereal)
- Added an IzzyOnDroid build without Sentry or the in-app updater (@nyxiereal)
- Added opt-in nightly updates (@nyxiereal)

## New features
- Added 1440p music-video quality (@nyxiereal)
- Added episode search on podcast pages (@nyxiereal)
- Added 150%, 175% and 200% display density presets (@mayuur-naik)
- Added system tray minimize settings on desktop (@l6t9)
- Desktop shows the current song in the window title (@nyxiereal)
- Improved lyrics romanization with on-device language detection (@nyxiereal)
- Added an option to hide the original script when romanization is shown (@ibratabian17)
- Restored adding songs to the library and sorting by listening time or download date (@nyxiereal)
- Saving an album or playlist no longer downloads it unless you turn that on, as in 13.x (@nyxiereal)
- Unavailable songs are greyed out (@nyxiereal)
- Added a Homebrew tap for macOS and Linux, and macOS support in the Nix flake (@nyxiereal @BierDav)

## Fixes
- Fixed shuffle, Repeat All and radio from Speed Dial (@kairosci @nyxiereal)
- Fixed Android playback stalling with audio offload or when audio focus is denied (@kairosci @nyxiereal)
- Fixed playlist imports from Spotify, Apple Music, Deezer and Tidal (@adrielGGmotion @kairosci @nyxiereal)
- Fixed macOS not reopening after being hidden and a macOS tray hang (@ibratabian17 @applxcake)
- Fixed Linux window crashes and audio output (@kairosci @nyxiereal)
- Reduced desktop CPU use (@nyxiereal)
- Fixed downloads not resuming after a restart (@adrielGGmotion)
- Fixed word-by-word lyrics while casting and Gemini translations (@ibratabian17)
- Fixed desktop cast receivers disconnecting and DLNA on Android (@adrielGGmotion @nyxiereal)
- Last.fm scrobbles are kept until you sign in again after a session expires (@nyxiereal)
- Fixed iOS playback startup and seeking (@nyxiereal)
- Fixed the AI-artist blocklist and desktop clipboard (@CrackedOnTiti @f6466553-lab)

New contributors: @mayuur-naik (#4718), @f6466553-lab (#4731), @CrackedOnTiti (#4818) and @BierDav (#4953)

Full changelog: https://github.com/MetrolistGroup/Metrolist/commits/v14.0.1

---v14.0.0
# First public multiplatform release
Metrolist 14.0.0 replaces the standalone Android app and adds desktop and iOS support.

## Highlights
- Added Windows portable ZIPs and an x64 installer, macOS DMGs, and Linux AppImages, with x64 and ARM64 desktop builds (@l6t9 @nyxiereal @applxcake)
- Added iOS and iPadOS 17+ support through an unsigned IPA that needs signing before sideloading (@nyxiereal)
- Redesigned the app with Material 3 Expressive, new player layouts and an Expressive mini player (@mostafaalagamy @alexxbytes @isotjs)
- Improved Android TV remote navigation and added pinned playlists and song queue actions in Android Auto (@nyxiereal)

## New features
- Added music-video playback on Android and desktop, plus YouTube live audio and video (@nyxiereal @l6t9 @applxcake)
- Added ListenBrainz scrobbling alongside Last.fm (@nyxiereal)
- Import playlists from Spotify, Apple Music, Deezer, Tidal and Amazon Music (@nyxiereal)
- Import compatible InnerTune, ViMusic, Kreate, SimpMusic and Prism backups on Android and desktop (@nyxiereal)
- Added optional blocking of AI-generated artists and local hiding of artists and podcasts (@nyxiereal)
- Added SponsorBlock skipping for podcast episodes on Android and desktop (@nyxiereal)
- Added opt-in Device Connect pairing and remote playback between Android and desktop on the local network (@adrielGGmotion @nyxiereal)
- Added Lyprio, lrc.red, SimpMusic and Unison lyrics sources, provider search and an editor for lyrics and word timings (@l6t9 @nyxiereal @ibratabian17)
- Added custom font imports and on-demand Google Sans downloads on Android (@nyxiereal @adrielGGmotion)

## Changes from 13.x
- Moved playback, library, settings and integrations into a Kotlin Multiplatform codebase (@l6t9 @mostafaalagamy @nyxiereal)
- MetroEQ is available across platforms, with directly editable bands and AutoEQ profile imports (@kairosci @nyxiereal)
- Casting on Android and desktop supports Google Cast without Google Play Services, FCast, DLNA and Sonos (@nyxiereal @ibratabian17)
- Listen Together rooms now work across Android, desktop and iOS (@nyxiereal)
- Android suspends paused-player timers and limits Cast discovery to the foreground device picker (@nyxiereal)
- Removed two retired lyrics providers; music alarms are not included

## Fixes
- Corrected crossfade gain with silence skipping and volume normalization (@kairosci @nyxiereal)
- Preserved duplicate song occurrences when importing foreign playlists (@nyxiereal)
- Restored offline browsing of saved YouTube playlists in Android Auto (@nyxiereal)
- Rejected Lyprio results for the wrong artist and preserved manual lyric edits when switching providers (@nyxiereal)

## Known limitations
- iOS does not yet support music-video playback, casting, Device Connect, SponsorBlock or foreign-app backup import
- iOS HLS fallback streams cannot use MetroEQ or independent pitch adjustment

Full changelog: https://github.com/MetrolistGroup/Metrolist/commits/v14.0.0

---v13.7.0
# Multiplatform status update
The multiplatform app remains in alpha. To try it, join our Discord and donate at least $1 to support development.

## Highlights
- Migrated networking to InnerTubeX with automatic client fallback (@nyxiereal)
- Reduced memory use and background work in large libraries, History, Cache, Android Auto, and audio processing (@makro17 @nyxiereal)
- Repaired older-version upgrades, Android Auto browsing, artist metadata, and YouTube channel switching (@nyxiereal)
- Improved login, account loading, uploads, downloads, caching, metadata editing, and playlist sync (@nyxiereal)
- Restored the classic app icon (@nyxiereal)

## New features
- Choose whether songs are added to the start or end of playlists (@nyxiereal)
- Added lyrics for Jewish music (@alltechdev)
- Added detailed, copyable playback error reports (@nyxiereal)
- Added a unified update prompt for standalone Android and multiplatform releases (@nyxiereal)
- Added Inception AI models and improved lyric translation output (@nyxiereal)
- Restored universal x86 and x86_64 support (@nyxiereal)

## Fixes and improvements
- Fixed missing or cropped artwork and improved timed and Cyrillic lyrics (@RizkLee @GameOn223 @Cocoa2219 @nyxiereal)
- Preserved manual metadata edits during refreshes and corrected Cache Playlist contents (@nyxiereal)
- Fixed repeat and shuffle with crossfade, Listen Together stutter, and paused queues restarting at the end (@nyxiereal)
- Fixed per-song volume normalization and improved playback recovery (@nyxiereal)
- Fixed dismissed media controls reappearing and several startup crashes (@nyxiereal)
- Protected local likes from incomplete sync responses and improved uploaded-song handling (@nyxiereal)
- Updated dependencies and CI (@nyxiereal)

New contributors: @RizkLee (#4277), @GameOn223 (#4269), and @makro17 (#4270)

Full changelog: https://github.com/MetrolistGroup/Metrolist/compare/v13.6.3...v13.7.0

---v13.6.3

This hotfix repairs lyrics and the media controller.

---v13.6.2
# Multiplatform development
We are fixing the remaining bugs in the multiplatform app and preparing for release. It is still at least a couple of weeks away.

# Major changes
- Fixed playback issues caused by changes that also broke official apps (@nyxiereal)
- Fixed playlist sync duplication and out-of-memory crashes (@kairosci)
- Improved automatic player configuration updates for future YouTube changes (@mostafaalagamy @nyxiereal)

## Notable new features
- Added support for updates and migration to the multiplatform app (@nyxiereal)

## Other improvements
- Improved Android Auto voice search matching and radio queue generation (@FireLion137)
- Added an Android Auto search limit and optimized local searches to prevent out-of-memory crashes (@FireLion137)
- Fixed podcast playback errors (@kairosci)
- Fixed crossfade timing at non-default playback speeds (@kairosci)
- Fixed the app lingering in the background after it was closed (@kairosci)
- Fixed sleep timer dialog layouts and menus containing long translated text (@kairosci)
- Fixed the persistent shuffle setting not working (@SimoneFelici)
- Dimmed the repeat button when repeat is disabled (@arpitagarwal1301)
- Rounded the corners of exported lyrics images (@arpitagarwal1301)
- Updated dependencies (@nyxiereal)

## New contributors
* @SimoneFelici made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/4102
* @arpitagarwal1301 made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/4178

Full changelog: https://github.com/MetrolistGroup/Metrolist/compare/v13.6.1...v13.6.2

---v13.6.1
# Multiplatform development
We aim to release the Kotlin Multiplatform version of Metrolist within the next month. Until then, the current app remains in maintenance mode and receives bug fixes and minor improvements.

# Major changes
- Improved playback reliability and recovery from YouTube player failures (@alltechdev @JASK625 @kairosci @mostafaalagamy @nyxiereal)
- Fixed black screens, startup crashes, and playback freezes (@kairosci @mostafaalagamy @nyxiereal)
- Improved Listen Together synchronization (@nyxiereal)

## Notable new features
- Added refreshed branding and an optional dynamic app icon (@mostafaalagamy)
- Added predictive back support and improved landscape scaling (@HansHolz09 @kairosci)

## Other improvements
- Fixed login, logout, and backup restoration issues (@mostafaalagamy @kairosci @nyxiereal)
- Fixed incorrect artist names, song durations, podcast metadata, and missing artwork (@alltechdev @kairosci @mostafaalagamy @nyxiereal)
- Fixed Android Auto freezes and playback delays (@kairosci)
- Fixed foreground service ANRs and multiple other crashes (@kairosci @mostafaalagamy)
- Fixed sleep timer crashes and restored saved defaults (@johannesbrauer @mostafaalagamy)
- Improved library sync performance and YouTube player compatibility (@mostafaalagamy @nyxiereal)

## New contributors
* @HansHolz09 made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/3837

Full changelog: https://github.com/MetrolistGroup/Metrolist/compare/v13.6.0...v13.6.1

---v13.5.0
# Maintenance mode
Metrolist is in maintenance mode. We accept only bug fixes and minor improvements. Do not submit PRs for new features or major changes.

# Major changes
- Rewrote the Discord RPC integration again (@adrielGGmotion @nyxiereal)
- Fixed random playback issues and pauses (@DanielSchmerber @isotjs)
- Fixed display issues with liked songs, playlists, albums and search results (@adrielGGmotion @nyxiereal)

## Notable new features
- Added a toggle for automatic radio queue generation (@FireLion137)
- Added automatic tablet UI scaling (@kairosci)
- Switch from repeat one to repeat all after a song change (@sunjeetkajla)

## Other improvements
- Fixed covers sometimes failing to load (@Arjuanto)
- Fixed artist name splitting and made the names clickable (@kairosci)
- Fixed multiple crashes (@kairosci @nyxiereal)
- Improved audio normalization (@kairosci)
- Fixed search results not being combined properly (@kairosci)
- Fixed 'High quality' option not choosing the highest quality option (@kairosci)
- Fixed history sync not working (@kairosci)

## New contributors
- @DanielSchmerber made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/3777
- @Arjuanto made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/3780

---v13.4.3
# Maintenance mode
Metrolist is in maintenance mode. We accept only bug fixes and minor improvements. Do not submit PRs for new features or major changes.

# Major changes
- Rewrote the Discord RPC integration (@adrielGGmotion)
- Improved the look of playlist screens (@adrielGGmotion)
- Added a new playlist widget (@David-2765 @AntonioDionisio05)

## Notable new features
- Added Apple Music lyrics support (@adrielGGmotion)
- Added a normalization level selector (@Jeff0945)
- Added an option to hide monthly and weekly most-played playlists (@isotjs)

## Other improvements
- Improved performance and stability (@adrielGGmotion @nyxiereal)
- Fixed Devanagari lyrics display (@cloud-zip)
- Improved lyrics fetching speed (@nyxiereal)
- Fixed crashes and some memory leaks (@nyxiereal)
- Fixed images being low resolution for some users (@adrielGGmotion)
- Fixed playlist paging (@kairosci)
- Made smaller improvements (@kairosci)

## New contributors
- @Jeff0945 made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/3358

---v13.4.2
# Maintenance mode
Metrolist is in maintenance mode. We accept only bug fixes and minor improvements. Do not submit PRs for new features or major changes.

# Major changes
- Fixed random crashes and some memory leaks (@nyxiereal)
- Fixed issues with uploading songs to YouTube (@kairosci)
- Fixed playback for uploaded songs (@punkscience)

## Notable new features
- EQ screen redesign and guided AutoEQ profile import (@ndellagrotte)
- Automatically create database backups before updates (@nyxiereal)

## Other improvements
- Improved support for Android Auto (@cmeka)
- Brought back the copy lyrics button for experimental lyrics (@nyxiereal)
- Fixed the re-sync button for experimental lyrics (@nyxiereal)
- Fixed listen together not working (@nyxiereal)
- Added back support for choosing an account upon login (@nyxiereal)
- Added concurrent lyrics fetching, fixed fetch ordering and optimized LyricsPlus server selection (@ibratabian17)
- Corrected the play-next shuffle order (@johannesbrauer)
- Improved the Android Auto icon (@ThatOneCalculator)

## New contributors
- @ndellagrotte made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/3487
- @cmeka made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/3534
- @punkscience made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/3517

---v13.4.1
# Maintenance mode
Metrolist is in maintenance mode. We accept only bug fixes and minor improvements. Do not submit PRs for new features or major changes.

# Major changes
- Fixed cached songs showing up in the downloads playlist (@nyxiereal)
- Fixed multiple playback issues and prepared for YouTube's player changes (@mostafaalagamy @nyxiereal)

## Notable new features
- Added direct playback by pasting URLs into search (@nyxiereal)
- Added a search bar to the Library screen (@isotjs)
- Added a setting to bind pitch and speed together (@sasha-melech)
- Added support for Gemini voice playback (@FireLion137)
- Added an option to choose the highest available audio quality (@nyxiereal @kairosci)
- Added a button to create a playlist from the Library screen (@SunjeetKajla)

## Other improvements
- Moved the resync button to the lyrics menu (@nyxiereal)
- Fixed player reset after IO errors (@kairosci)
- Multiple improvements to lyrics fetching and parsing (@kairosci @nyxiereal @ibratabian17)
- Added a setting to disable autoplay (@kairosci)
- Fixed foreground/background service crashes (@kairosci)
- Fixed Play next not working (@johannesbrauer)
- Fixed database updates when removing downloads (@kairosci)
- Used LyricsPlus caching to lower server load (@binimum)
- Performance optimizations (@stopper2408)
- Prefetch lyrics for the next song if currently viewing lyrics (@nyxiereal)
- Fixed multiple issues with Listen Together (@nyxiereal)
- Fixed multiple issues with the experimental lyrics (@nyxiereal)
- Fixed pause music on task clear not working (@nyxiereal)

## New contributors
* @ibratabian17 made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/3474
* @sasha-melech made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/3301
* @FireLion137 made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/3500
* @binimum made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/3493
* @stopper2408 made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/3506
* @SunjeetKajla made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/3505

Full changelog: https://github.com/MetrolistGroup/Metrolist/compare/v13.4.0...v13.4.1
---v13.4.0
# Maintenance mode
Metrolist is in maintenance mode. We accept only bug fixes and minor improvements. Do not submit PRs for new features or major changes.

This April 1 release starts maintenance mode. Metrolist development continues.

# Major changes
- Multiple playback fixes and reliability improvements (@alltechdev)
- Updated the lyrics engine to improve accuracy and usability (@adrielGGmotion)
- Fixed multiple crash issues (@kairosci, @nyxiereal)
- Multiple improvements to Android Auto support (@andker87)
- Fixed multiple grammar and text inconsistency issues in the project (@TheRebo)

## Notable new features
- Added support for treating cached songs as offline songs (@kairosci)
- Added music alarm scheduling (@0xarchit)
- Added miniplayer styles (@johannesbrauer)
- Added a button to copy all song lyrics to the clipboard (@kairosci)
- Added listening-time transfers between songs on the stats page (@finley-webber)
- Added customization support for the AI prompt used for translations (@nyxiereal)
- Added a notification-based music recognition for the QS tile shortcut (@isotjs)

## Other improvements
- Fixed incorrect artist order for multi-artist songs (@AntonioDionisio05)
- Fixed playtime in the stats page not being fully visible (@David-2765)
- Improved radio startup from the currently playing track (@luigiwwmf)
- Improved the UI for tablets (@adrielGGmotion)
- Improved the About Screen layout (@adrielGGmotion)
- Fixed ghost adds on playlists (@johannesbrauer)
- Improved search focus and navigation behavior (@saivijaychandan)
- Added album navigation on song title click regardless of play source (@gergesh)
- Prevented UI state reset when switching apps (@mostafaalagamy)
- Restored the Daily Discover title in the Home screen (@mostafaalagamy)
- Fixed listen together audio choppiness (@nyxiereal)
- Redesigned romanization and account settings (@omardotdev)
- Improved the design of the sleep timer dialog (@johannesbrauer)
- Redesigned some components to use Material 3 Expressive (@johannesbrauer)
- Fixed links in the README (@Lolen10 @nyxiereal)

## New contributors
* @AntonioDionisio05 made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/3255
* @David-2765 made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/3271
* @luigiwwmf made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/3293
* @gergesh made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/3300
* @Lolen10 made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/3328

Full changelog: https://github.com/MetrolistGroup/Metrolist/compare/v13.3.0...v13.3.1
---v13.3.0
# Major changes
- Added song uploads and deletion (@alltechdev)
- Multiple playback fixes and reliability improvements (@alltechdev, @mostafaalagamy)
- Fixed ProGuard rules that broke reproducible builds (@nyxiereal)
- Fixed ProGuard rules that removed Listen Together protobuf classes (@mostafaalagamy)
- Added a playlist export option to the playlist context menu (@nyxiereal)

## Notable new features
- Added a Play all action for the stats page (@isotjs)
- Added a quick settings tile for recognizing music (@nyxiereal)
- Added automatic sleep timer options and integrated fade-out volume handling (@isotjs)
- Added a profile search filter (@alltechdev)
- Added channel subscriptions for podcasts and artists (@alltechdev)

## Other improvements
- Fixed cached images not clearing properly and cached covers not showing when offline (@nyxiereal)
- Removed useless and stale strings from the codebase (@nyxiereal)
- Refined the song details view (@omardotdev)
- Added support for Mistral AI models (@nyxiereal)
- Redesigned Last.fm integration settings (@omardotdev)
- Fixed crashes when importing CSV files (@nyxiereal)
- Prevented guest playback while in Listen Together (@nyxiereal)
- Fixed podcasts not working for logged-out users (@alltechdev)
- Updated dependencies (@nyxiereal)

## New contributors
* @isotjs made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/3090

Full changelog: https://github.com/MetrolistGroup/Metrolist/compare/v13.2.1...v13.3.0
---v13.2.1
>[!WARNING]
>Listen Together does not work in v13.2.1. Use v13.2.0 if you need it.

## Hotfixes
- Fixed interface lag
- Fixed navigation to local playlists pinned in Speed Dial
- Removed "cache songs only after playback has started" option

Full changelog: https://github.com/MetrolistGroup/Metrolist/compare/v13.2.0...v13.2.1
---v13.2.0
# Major changes
- Fixed playback breaking due to YouTube's February 2026 n-transform changes (@alltechdev)
- Added full podcast library support (@mostafaalagamy & @alltechdev)
- Redesigned loading, Changelog, and About screens (@adrielGGmotion)
- Improved app startup time via parallelized home screen loading (@mostafaalagamy)

## Notable new features
- Added an option to cache songs only after playback has started (@kairosci)
- Added a music recognizer home screen widget (@mostafaalagamy)
- Rewrote the music recognizer in pure Kotlin to remove its NDK dependency and reduce APK size (@mostafaalagamy)
- Added the LyricsPlus provider, AI lyric fixes, untranslation support and provider priority settings (@nyxiereal)
- Switched Listen Together to protobuf to lower latency and improve reliability (@nyxiereal)
- Added an auto-approve setting for Listen Together song requests (@nyxiereal)
- Added an option to persist the sleep timer default value (@johannesbrauer)
- Added a dialog on logout to keep or clear library data (@alltechdev)

## Other improvements
- Fixed backup restore causing playback errors due to stale auth credentials (@alltechdev)
- The CSV import dialog is now scrollable (@kairosci)
- Fixed Android 15 foreground service crashes (@kairosci)
- Fixed a crash on the About screen on some devices (@mostafaalagamy)
- Fixed home screen playlist navigation routing to wrong screen (@mostafaalagamy)
- Fixed crash when creating local playlists (@mostafaalagamy)

## New contributors
* @johannesbrauer made their first contribution in https://github.com/MetrolistGroup/Metrolist/pull/2991

Full changelog: https://github.com/MetrolistGroup/Metrolist/compare/v13.1.1...v13.2.0
