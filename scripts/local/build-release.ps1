# Pre-tag smoke build only. GitHub Actions publishes Muse releases; see docs/releasing.md.
# CI is the only verification; see AGENTS.md "Builds run on GitHub".
# Builds a signed Muse Android release APK with the keystore in <workspace>\signing.
# Usage: .\build-release.ps1 [-SigningDir <path>]
param(
    [string] $SigningDir
)

$ErrorActionPreference = 'Stop'

$repo = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)
if (-not $SigningDir) { $SigningDir = Join-Path (Split-Path -Parent $repo) 'signing' }

$propsPath = Join-Path $SigningDir 'key.properties'
if (-not (Test-Path $propsPath)) { throw "Missing $propsPath" }

$props = @{}
Get-Content $propsPath | Where-Object { $_ -match '=' -and $_ -notmatch '^\s*#' } | ForEach-Object {
    $k, $v = $_ -split '=', 2
    $props[$k.Trim()] = $v.Trim()
}

$jdk = Get-ChildItem 'C:\Program Files\Eclipse Adoptium' -Directory -Filter 'jdk-25*' -ErrorAction SilentlyContinue |
    Sort-Object Name -Descending | Select-Object -First 1
if (-not $jdk) { throw 'Temurin 25 not found under C:\Program Files\Eclipse Adoptium' }
$env:JAVA_HOME = $jdk.FullName

$env:KEYSTORE_PATH = $props.storeFile
$env:KEYSTORE_PASSWORD = $props.storePassword
$env:KEY_ALIAS = $props.keyAlias
$env:KEY_PASSWORD = $props.keyPassword

Push-Location $repo
try {
    # A daemon started by another IDE's JRE breaks JdkImageTransform, so restart with this JDK.
    cmd /c "gradlew.bat --stop" | Out-Null
    cmd /c "gradlew.bat :androidApp:assembleRelease -Porg.gradle.java.installations.auto-detect=false --no-configuration-cache --console=plain"
    if ($LASTEXITCODE -ne 0) { throw "Gradle failed with exit code $LASTEXITCODE" }

    $apk = Get-ChildItem 'androidApp\build\outputs\apk\release\*.apk' |
        Where-Object { $_.Name -notmatch 'unsigned' } | Select-Object -First 1
    if (-not $apk) { throw 'Signed release APK not found' }

    $target = Join-Path (Split-Path -Parent $repo) 'Muse-release.apk'
    Copy-Item $apk.FullName $target -Force
    Write-Host "Signed APK: $target"
} finally {
    Pop-Location
}
