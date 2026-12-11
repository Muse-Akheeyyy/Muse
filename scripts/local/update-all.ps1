# Fetches and fast-forwards every git clone in the workspace beside this repository.
# Usage: .\update-all.ps1
$ErrorActionPreference = 'Continue'

$repo = Split-Path -Parent (Split-Path -Parent $PSScriptRoot)
$workspace = Split-Path -Parent $repo

Get-ChildItem -Path $workspace -Directory -Force |
    Where-Object { Test-Path (Join-Path $_.FullName '.git') } |
    Sort-Object Name |
    ForEach-Object {
        $name = $_.Name
        $upstream = git -C $_.FullName rev-parse --abbrev-ref '@{u}' 2>$null
        if ($LASTEXITCODE -ne 0 -or -not $upstream) {
            Write-Host ("{0,-24} no upstream branch, skipped" -f $name)
            return
        }
        $out = git -C $_.FullName pull --ff-only --depth 1 2>&1
        if ($LASTEXITCODE -ne 0) {
            Write-Host ("{0,-24} FAILED: {1}" -f $name, ($out -join ' | '))
        } else {
            Write-Host ("{0,-24} {1}" -f $name, ($out | Select-Object -Last 1))
        }
    }

# Submodules of Muse move with its commits.
Push-Location $repo
try {
    git submodule update --init --recursive --depth 1
} finally {
    Pop-Location
}

Write-Host "Done."
