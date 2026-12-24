# Crash recovery

## Database downgrades

The version guard rejects a successfully read newer database version. Missing, corrupt, locked or unreadable databases continue into normal initialization/recovery. The probe never repairs or replaces a database.

Android legacy migration recovery can preserve the unreadable original under `files/legacy-library-recovery/` before continuing with an empty library. Acknowledging a downgrade report cannot open an incompatible database; a compatible app is required.

## Reports

Crash storage is independent of Room and settings. Android uses `files/crashes`.

Reports record timestamp, app version, platform/device and stack trace. The store keeps the newest 50 and limits stack traces to 256 KiB of characters. It redacts credentials, authorization headers, cookie tails and signed URL queries before atomic publication. Invalid records are ignored. Files stay private until explicit sharing or upload.

Crash UI and export labels use base English resources so maintainers can read reports across locales. Keep the [non-translatable crash keys](strings.md#translation-mechanics) separate from generic translated actions.

The crash screens in `shared` (`CrashScreen` and `CrashLogsScreen`, both in `CrashTheme`) must stay independent of settings, Room and Koin, because any of those can be the cause of the crash. Android 12 and newer use the wallpaper colors, and everything else uses the default theme color.

Crash screens ask users to share the report link or log instead of a screenshot. While visible, Android 14+ observes the activity's screen-capture callback. Older Android versions have no detector. The shared alert reuses copy and share/export actions without uploading reports. In the saved-report list, it uses the selected report or the newest report when none is selected.

## Android handoff

`App.attachBaseContext` installs handling before locale and startup. A pending fatal report bypasses normal initialization. Startup failures save the first report, stop remaining setup and cancel waiting database readers.

The launcher waits for focus and opens private `CrashActivity` in `:crash`. Recovery acknowledges the report before rendering and terminates the damaged main process. The separate public logs entry forwards no caller extras. Recovery avoids ordinary application initialization and can check/install updates independently.

Background uncaught failures may be unable to open an activity immediately. The next launcher start handles the pending report. The recovery process does not install another recovery handler.

## Settings recovery

Startup repairs legacy enum names even when the settings migration marker is current. Valid ordinals stay unchanged. Unreadable names use the preference's declared default.

Settings writers publish complete snapshots through synced temporary files and atomic replacement where supported. Preserve pending writes on failure. `Properties.store(OutputStream)` and `load(InputStream)` handle Windows paths and Unicode; do not repair them with raw-text substitutions.

If preserving or reading an original fails, keep it and block replacement for that process. Skip migrations that would overwrite an unpreserved file. Encrypted backups retain encrypted bytes. POSIX files use owner-only permissions; Windows retains profile access controls.

Recovery logs file names and exception types, never keys, values, decrypted data or exception messages. Backups can contain credentials and must stay private.

## Verification

Run affected [platform checks](checks.md#platform-checks). Use disposable storage, preserving database files and sidecars. Check startup failure, pending-report restart, downgrade rejection, corrupt settings, failed backup creation and export redaction.
