$ErrorActionPreference = "Stop"
$scriptDir = Split-Path -Parent $PSCommandPath
$runner = Join-Path $scriptDir "scripts\run-shop-e2e.ps1"

& $runner @args
exit $LASTEXITCODE
