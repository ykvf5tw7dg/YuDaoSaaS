param(
    [string]$Module = "",
    [switch]$All,
    [switch]$Base,
    [switch]$Dashboard,
    [switch]$Product,
    [switch]$Member,
    [switch]$Cart,
    [switch]$Purchase,
    [switch]$Security,
    [string]$BaseUrl = "",
    [string]$ApiBaseUrl = "",
    [string]$Username = "",
    [string]$Password = "",
    [string]$SensitivePassword = "",
    [string]$BackupPassword = "",
    [switch]$Headed
)

$ErrorActionPreference = "Stop"
$scriptDir = Split-Path -Parent $PSCommandPath
$argsList = @()

if ($All) {
    $Module = "all"
}
if ($Base) {
    $Module = "base"
}
if ($Dashboard) {
    $Module = "dashboard"
}
if ($Product) {
    $Module = "product"
}
if ($Member) {
    $Module = "member"
}
if ($Cart) {
    $Module = "cart"
}
if ($Purchase) {
    $Module = "purchase"
}
if ($Security) {
    $Module = "security"
}

if (-not [string]::IsNullOrWhiteSpace($Module)) {
    $argsList += @("--module", $Module)
}
if (-not [string]::IsNullOrWhiteSpace($BaseUrl)) {
    $argsList += @("--base-url", $BaseUrl)
}
if (-not [string]::IsNullOrWhiteSpace($ApiBaseUrl)) {
    $argsList += @("--api-base-url", $ApiBaseUrl)
}
if (-not [string]::IsNullOrWhiteSpace($Username)) {
    $argsList += @("--username", $Username)
}
if (-not [string]::IsNullOrWhiteSpace($Password)) {
    $argsList += @("--password", $Password)
}
if (-not [string]::IsNullOrWhiteSpace($SensitivePassword)) {
    $argsList += @("--sensitive-password", $SensitivePassword)
}
if (-not [string]::IsNullOrWhiteSpace($BackupPassword)) {
    $argsList += @("--backup-password", $BackupPassword)
}
if ($Headed) {
    $argsList += "--headed"
}

Push-Location $scriptDir
try {
    node .\run.mjs @argsList
    exit $LASTEXITCODE
} finally {
    Pop-Location
}
