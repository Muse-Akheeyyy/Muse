# Runs Muse Gradle tasks with the Java 25 toolchain the build requires.
# CI is the only verification; see AGENTS.md "Builds run on GitHub". This wrapper is
# for reproducing a failure CI already reported, not for building.
# Usage: .\gradle.ps1 :androidApp:assembleDebug
param(
    [Parameter(ValueFromRemainingArguments = $true)]
    [string[]] $Tasks
)

$ErrorActionPreference = 'Stop'

$repo = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)

# The build requires Java 25.0.5.1+ (CVE-2026-114938). Prefer an installed
# Temurin that satisfies it; otherwise let the daemon JVM criteria in
# gradle\gradle-daemon-jvm.properties provision the pinned JDK.
$minimum = [version]'25.0.5.1'
$roots = @(
    'C:\Program Files\Eclipse Adoptium',
    (Join-Path $env:USERPROFILE '.jdks')
)
$candidates = $roots |
    Where-Object { Test-Path $_ } |
    ForEach-Object { Get-ChildItem $_ -Directory -Filter 'jdk-25*' -ErrorAction SilentlyContinue } |
    ForEach-Object {
        if ($_.Name -match '^jdk-(\d+(?:\.\d+)+)') {
            [pscustomobject]@{ Version = [version]$Matches[1]; Path = $_.FullName }
        }
    } |
    Where-Object { $_.Version -ge $minimum } |
    Sort-Object Version -Descending

if ($candidates) {
    $env:JAVA_HOME = $candidates[0].Path
} else {
    Write-Warning "No installed Temurin 25.0.5.1+ found; Gradle will provision the pinned JDK for its daemon."
}

if (-not $Tasks -or $Tasks.Count -eq 0) { $Tasks = @('tasks') }

Push-Location $repo
try {
    # Gradle writes progress to stderr, which Windows PowerShell would treat as a
    # terminating error under 'Stop'.
    $ErrorActionPreference = 'Continue'
    & .\gradlew.bat @Tasks
    exit $LASTEXITCODE
} finally {
    Pop-Location
}
