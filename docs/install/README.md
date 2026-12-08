# Install Muse

Muse ships on Android only. Read the [Android guide](android.md) for the app itself.

## Get the package

Each [release](https://github.com/Muse-Akheeyyy/Muse/releases/latest) attaches `Muse.apk`.

## Verify a download

Releases do not attach a checksum file. To verify a transfer, calculate the package's SHA-256 digest before and after copying it and compare the two values. Enter the full path when prompted. On a computer, use PowerShell:

```powershell
$package = Read-Host 'Downloaded file path'
Get-FileHash -Algorithm SHA256 -LiteralPath $package
```

Compare all 64 hexadecimal characters with the earlier value. Letter case does not matter.

A mismatch means you should download the file again. Do not install a mismatched file. A checksum confirms that the file matches your earlier copy; it is not a code-signing certificate.

## Before updating or uninstalling

Export a backup from Muse's settings and keep it outside the app's storage. Keep downloaded music separately if you need it. Do not assume a backup includes every downloaded audio file.

Avoid downgrading a database created by a newer version; see [downgrade safety](../crash-recovery.md). Uninstalling the app deletes its local data.

If installation or startup still fails, include the APK filename, app version, Android version, CPU architecture and the exact error in a report to the [issue tracker](https://github.com/Muse-Akheeyyy/Muse/issues).
