param(
  [string]$RepoDir = "D:\deploy\ruoyi-vue-pro-dev2",
  [string]$Branch = "dev",
  [string]$DeployRoot = "D:\deploy\ruoyi-release",
  [string]$FrontendMode = "test",
  [string]$BackendProfile = "test",
  [int]$KeepBackups = 10,
  [switch]$SkipFrontend,
  [switch]$SkipBackend,
  [switch]$RestartBackend
)

$ErrorActionPreference = 'Stop'

function Write-Step([string]$msg) {
  Write-Host "`n==== $msg ====\n" -ForegroundColor Cyan
}

function Ensure-Dir([string]$path) {
  if (!(Test-Path -LiteralPath $path)) {
    New-Item -ItemType Directory -Path $path | Out-Null
  }
}

function Invoke-Checked([string]$command, [string]$workdir) {
  Write-Host "> $command" -ForegroundColor DarkGray
  Push-Location $workdir
  try {
    Invoke-Expression $command
    if ($LASTEXITCODE -ne 0) {
      throw "Command failed with exit code $LASTEXITCODE: $command"
    }
  } finally {
    Pop-Location
  }
}

$frontendDir = Join-Path $RepoDir "yudao-ui\yudao-ui-admin-vue3"
$backendDir = Join-Path $RepoDir "yudao-server"

$releaseDir = Join-Path $DeployRoot "releases"
$backupDir = Join-Path $DeployRoot "backups"
$currentDir = Join-Path $DeployRoot "current"
$frontendLiveDir = Join-Path $currentDir "frontend"
$backendLiveDir = Join-Path $currentDir "backend"

Ensure-Dir $DeployRoot
Ensure-Dir $releaseDir
Ensure-Dir $backupDir
Ensure-Dir $currentDir

$timestamp = Get-Date -Format "yyyyMMdd-HHmmss"
$newRelease = Join-Path $releaseDir $timestamp
Ensure-Dir $newRelease

Write-Step "1) 拉取最新代码"
Invoke-Checked "git fetch --all --prune" $RepoDir
Invoke-Checked "git checkout $Branch" $RepoDir
Invoke-Checked "git pull origin $Branch" $RepoDir
$commitId = (git -C $RepoDir rev-parse --short HEAD).Trim()
Write-Host "当前提交: $commitId" -ForegroundColor Green

if (-not $SkipFrontend) {
  Write-Step "2) 编译前端 ($FrontendMode)"
  Invoke-Checked "pnpm install --frozen-lockfile" $frontendDir
  Invoke-Checked "pnpm build:$FrontendMode" $frontendDir

  $distDir = Join-Path $frontendDir "dist"
  if (!(Test-Path -LiteralPath $distDir)) {
    throw "前端编译产物不存在: $distDir"
  }

  $frontendReleaseDir = Join-Path $newRelease "frontend"
  Copy-Item -Recurse -Force $distDir $frontendReleaseDir
}

if (-not $SkipBackend) {
  Write-Step "3) 编译后端"
  Invoke-Checked "mvn -T 1C -DskipTests clean package" $RepoDir

  $jarPath = Join-Path $backendDir "target\yudao-server.jar"
  if (!(Test-Path -LiteralPath $jarPath)) {
    throw "后端编译产物不存在: $jarPath"
  }

  $backendReleaseDir = Join-Path $newRelease "backend"
  Ensure-Dir $backendReleaseDir
  Copy-Item -Force $jarPath (Join-Path $backendReleaseDir "yudao-server.jar")
}

Write-Step "4) 备份当前发布结果"
if (Test-Path -LiteralPath $frontendLiveDir) {
  Copy-Item -Recurse -Force $frontendLiveDir (Join-Path $backupDir "frontend-$timestamp")
}
if (Test-Path -LiteralPath $backendLiveDir) {
  Copy-Item -Recurse -Force $backendLiveDir (Join-Path $backupDir "backend-$timestamp")
}

Write-Step "5) 发布新版本"
if (Test-Path -LiteralPath $frontendLiveDir) { Remove-Item -Recurse -Force $frontendLiveDir }
if (Test-Path -LiteralPath $backendLiveDir) { Remove-Item -Recurse -Force $backendLiveDir }

if (-not $SkipFrontend) {
  Copy-Item -Recurse -Force (Join-Path $newRelease "frontend") $frontendLiveDir
}
if (-not $SkipBackend) {
  Copy-Item -Recurse -Force (Join-Path $newRelease "backend") $backendLiveDir
}

$meta = @{
  releaseTime = (Get-Date).ToString("yyyy-MM-dd HH:mm:ss")
  branch = $Branch
  commit = $commitId
  frontendMode = $FrontendMode
  backendProfile = $BackendProfile
}
$meta | ConvertTo-Json | Set-Content -Encoding UTF8 (Join-Path $currentDir "release.json")

Write-Step "6) 清理旧备份"
$allBackups = Get-ChildItem -Path $backupDir -Directory | Sort-Object LastWriteTime -Descending
if ($allBackups.Count -gt $KeepBackups) {
  $toDelete = $allBackups | Select-Object -Skip $KeepBackups
  foreach ($item in $toDelete) {
    Remove-Item -Recurse -Force $item.FullName
  }
}

if ($RestartBackend -and -not $SkipBackend) {
  Write-Step "7) 重启后端进程"
  $jarFile = Join-Path $backendLiveDir "yudao-server.jar"

  Get-CimInstance Win32_Process |
    Where-Object { $_.CommandLine -match 'yudao-server\\.jar' } |
    ForEach-Object { Stop-Process -Id $_.ProcessId -Force }

  $startCmd = "java -jar `"$jarFile`" --spring.profiles.active=$BackendProfile"
  Start-Process -FilePath "powershell.exe" -ArgumentList "-NoProfile -Command $startCmd" -WindowStyle Hidden
  Write-Host "后端已重启: $startCmd" -ForegroundColor Green
}

Write-Step "发布完成"
Write-Host "新版本目录: $newRelease"
Write-Host "当前版本信息: $(Join-Path $currentDir 'release.json')"
