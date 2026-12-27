# Install on Android

## Requirements and download

Use Android 7 or later, API 24. Download the universal APK through [the project channels](README.md#get-the-package). The release app ID is `io.github.museakheeyyy.muse`; debug builds use `io.github.museakheeyyy.muse.debug`. Muse keeps its own app ID and signing identity, so it installs beside other clients instead of updating them.

[Obtainium](https://github.com/ImranR98/Obtainium) can track the [Muse releases page](https://github.com/Muse-Akheeyyy/Muse/releases) for updates. Muse is not on IzzyOnDroid, OpenAPK or the Play Store.

## Install and verify

1. [Verify the APK checksum](README.md#verify-a-download).
2. Open the APK and allow installation from that browser or file manager when Android prompts.
3. Install, then remove that installation permission if no longer needed.
4. Complete onboarding and check the version in settings.
5. Play audio, lock the screen and check system controls. If signing in, verify the account after reopening.

## Android Auto

Complete onboarding first; playback services remain disabled until it finishes. Sideloaded media apps may also need Android Auto's developer **Unknown sources** setting, separate from Android's APK installation permission. Follow [Google's car-app testing instructions](https://developer.android.com/training/cars/testing#unknown-sources), then check Android Auto's Customize launcher list.

If the app is missing, report the phone/OS, Android Auto and app versions, package source and launcher-list state. If it appears but cannot browse, collect logs and see [service binding](../android-startup.md#service-binding).

## Update and uninstall

[Export a backup](README.md#before-updating-or-uninstalling). Install an APK with the same app ID and signing key over the existing app. Debug and release builds do not update each other.

The standard build's in-app updater installs through the Android package installer by default. While the update details screen is resumed, `UpdateInstallReceiver` launches any system confirmation prompt directly from that activity so it stays above Muse's task; if no update screen is resumed, Android 10 and newer post an update prompt notification (whose swipe dismissal aborts and clears the pending install) while older versions try launching the prompt and fall back to that notification on failure. In Settings > Updates, **Install updates with** can switch to root or [Shizuku](https://shizuku.rikka.app/). Both stream the verified APK into `pm install -i io.github.museakheeyyy.muse`, so no prompt appears, and choosing either runs `pm set-installer` to record Muse as its own installer. On Android 12 and newer the package installer also updates Muse without a prompt once it may install apps, using `UPDATE_PACKAGES_WITHOUT_USER_ACTION`, unless another app has claimed update ownership on Android 14 and newer. **Install updates automatically** downloads each update found by the startup or hourly check and installs it once playback is paused or stopped. After a failed automatic install it waits for the next launch. It needs one of those prompt-free paths. Installing closes Muse, which does not reopen by itself; `UpdateInstallReceiver` clears any pending confirmation prompt notification on `MY_PACKAGE_REPLACED`, and when update notifications are enabled, background or post-kill install failures post an error notification carrying the installer failure details.

Uninstalling removes private settings, library and downloads. Exported shared-storage files can remain. Preserve those files and backups before deleting data.

## Common problems

If Android says there was a problem parsing the package, free some storage first. Android keeps a reserve of up to 500 MB, and Android 15 shows this message for a valid APK when free space is below that reserve. If the message stays, [verify the checksum](README.md#verify-a-download): a truncated download causes it too. For other installation failures, check the Android requirement, app ID and signing key. For startup failure, record the exact build and device and use [crash recovery](../crash-recovery.md). Do not clear storage as a first step when a backup is still possible.
