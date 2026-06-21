param(
  [int]$BackendPort = 48080,
  [int[]]$FrontendPorts = @(3002, 3003),
  [string]$BackendProfile = "local",
  [string]$BackendJar = "yudao-server\target\yudao-server.jar",
  [int]$StartupTimeoutSeconds = 180,
  [ValidateSet("Prompt", "Yes", "No")]
  [string]$RebuildJar = "Prompt",
  [string]$MavenExe = "D:\maven\apache-maven-3.9.12\bin\mvn.cmd"
)

$scriptRoot = $PSScriptRoot
$rootBackendDir = Join-Path $scriptRoot "ruoyi-vue-pro"
$rootFrontendDir = Join-Path $scriptRoot "yudao-ui-admin-vue3"

if ((Test-Path $rootBackendDir) -and (Test-Path $rootFrontendDir)) {
  $workspaceRoot = $scriptRoot
  $backendDir = $rootBackendDir
  $frontendDir = $rootFrontendDir
} else {
  $backendDir = $scriptRoot
  $workspaceRoot = Split-Path -Parent $backendDir
  $frontendDir = Join-Path $workspaceRoot "yudao-ui-admin-vue3"
}

$backendJarPath = Join-Path $backendDir $BackendJar
$backendOutPath = Join-Path $workspaceRoot "backend.log"
$backendErrPath = Join-Path $workspaceRoot "backend.err.log"
$frontendOutPath = Join-Path $workspaceRoot "frontend.log"
$frontendErrPath = Join-Path $workspaceRoot "frontend.err.log"
$javaExe = (Get-Command java -ErrorAction SilentlyContinue).Source

if (-not (Test-Path $frontendDir)) {
  throw "Frontend directory not found: $frontendDir"
}

if (-not $javaExe) {
  throw "JAVA executable not found in PATH."
}

function Get-ListeningProcessIds {
  param([int[]]$Ports)

  $ids = @()
  foreach ($port in $Ports) {
    $ids += Get-NetTCPConnection -LocalPort $port -State Listen -ErrorAction SilentlyContinue |
      Select-Object -ExpandProperty OwningProcess
  }
  return ($ids | Where-Object { $_ } | Sort-Object -Unique)
}

function Stop-ProcessesOnPorts {
  param(
    [int[]]$Ports,
    [string[]]$AllowedProcessNames
  )

  $processIds = Get-ListeningProcessIds -Ports $Ports
  foreach ($pid in $processIds) {
    $process = Get-Process -Id $pid -ErrorAction SilentlyContinue
    if (-not $process) {
      continue
    }

    if ($AllowedProcessNames -and $AllowedProcessNames.Count -gt 0 -and ($process.Name -notin $AllowedProcessNames)) {
      Write-Host "Skip non-target process: Name=$($process.Name), Id=$pid"
      continue
    }

    Write-Host "Stopping process: Name=$($process.Name), Id=$pid"
    Stop-Process -Id $pid -Force -ErrorAction SilentlyContinue
  }
}

function Resolve-RebuildJar {
  if ($RebuildJar -eq "Yes") {
    return $true
  }
  if ($RebuildJar -eq "No") {
    return $false
  }

  if (-not (Test-Path $backendJarPath)) {
    Write-Host "Backend jar not found, packaging is required: $backendJarPath"
    return $true
  }

  $answer = Read-Host "Rebuild backend jar before startup? [y/N]"
  return ($answer -match "(?i)^(y|yes)$")
}

function Resolve-MavenExe {
  if (Test-Path $MavenExe) {
    return (Resolve-Path $MavenExe).Path
  }

  $configuredMaven = Get-Command $MavenExe -ErrorAction SilentlyContinue
  if ($configuredMaven) {
    return $configuredMaven.Source
  }

  $pathMaven = Get-Command "mvn.cmd" -ErrorAction SilentlyContinue
  if ($pathMaven) {
    return $pathMaven.Source
  }

  throw "Maven executable not found. Configure -MavenExe or add mvn.cmd to PATH."
}

function Invoke-BackendPackage {
  $resolvedMavenExe = Resolve-MavenExe
  Write-Host "Packaging backend jar with: $resolvedMavenExe"
  Push-Location $backendDir
  try {
    & $resolvedMavenExe -pl yudao-server -am -DskipTests package
    if ($LASTEXITCODE -ne 0) {
      throw "Maven package failed with exit code $LASTEXITCODE."
    }
  } finally {
    Pop-Location
  }
}

function Wait-ForListen {
  param(
    [int[]]$Ports,
    [int]$TimeoutSeconds = 20,
    [System.Diagnostics.Process]$WatchProcess = $null
  )

  function Get-Listener {
    param([int]$Port)
    $conn = Get-NetTCPConnection -LocalPort $Port -State Listen -ErrorAction SilentlyContinue | Select-Object -First 1
    if ($conn) {
      return $conn
    }

    $listeningLines = netstat -ano -p TCP | Select-String -Pattern "LISTENING"
    $line = $listeningLines | Where-Object { $_.ToString() -match ":$Port\s+" } | Select-Object -First 1
    if (-not $line) {
      return $null
    }

    $parts = ($line.ToString().Trim() -split '\s+')
    if ($parts.Count -lt 5) {
      return $null
    }

    $listenerPid = $null
    if (($parts[-1] -as [int])) {
      $listenerPid = [int]$parts[-1]
    }
    if (-not $listenerPid) {
      return $null
    }

    return [PSCustomObject]@{
      LocalAddress = $parts[1]
      LocalPort    = $Port
      OwningProcess = $listenerPid
    }
  }

  $deadline = (Get-Date).AddSeconds($TimeoutSeconds)
  $ticks = 0
  while ((Get-Date) -lt $deadline) {
    $ticks++
    foreach ($port in $Ports) {
      $conn = Get-Listener -Port $port
      if ($conn) {
        Write-Host "Found listener on port $($conn.LocalPort) after ${ticks}s"
        return $conn
      }
    }
    if ($WatchProcess -and $WatchProcess.HasExited) {
      throw "Process has exited before port became ready (ExitCode=$($WatchProcess.ExitCode))."
    }
    Start-Sleep -Seconds 1
  }
  return $null
}

function Wait-ForProcessStable {
  param(
    [System.Diagnostics.Process]$Proc,
    [string]$Tag,
    [string]$LogPath,
    [string]$ErrPath = $null
  )
  if (-not $Proc) {
    throw "[$Tag] Process not started."
  }

  if ($Proc.HasExited) {
    if ($ErrPath -and (Test-Path $ErrPath)) {
      Write-Host "[$Tag] stderr preview:"
      Get-Content -Path $ErrPath -Tail 20
    }
    if (Test-Path $LogPath) {
      Write-Host "[$Tag] stdout preview:"
      Get-Content -Path $LogPath -Tail 20
    }
    throw "[$Tag] process exited unexpectedly with code $($Proc.ExitCode)."
  }
}

$shouldRebuildJar = Resolve-RebuildJar

Stop-ProcessesOnPorts -Ports @($BackendPort) -AllowedProcessNames @("java")
Stop-ProcessesOnPorts -Ports $FrontendPorts -AllowedProcessNames @("node")

if ($shouldRebuildJar) {
  Invoke-BackendPackage
}

if (-not (Test-Path $backendJarPath)) {
  throw "Backend jar not found: $backendJarPath"
}

$backendCommand = "cd /d `"$backendDir`" && `"$javaExe`" -jar `"$backendJarPath`" --spring.profiles.active=$BackendProfile 1> `"$backendOutPath`" 2> `"$backendErrPath`""
$frontendCommand = "cd /d `"$frontendDir`" && npm.cmd run dev 1> `"$frontendOutPath`" 2> `"$frontendErrPath`""

$backendProc = Start-Process -FilePath "cmd.exe" -ArgumentList @(
  "/c",
  $backendCommand
) -PassThru -WindowStyle Hidden
$frontendProc = Start-Process -FilePath "cmd.exe" -ArgumentList @(
  "/c",
  $frontendCommand
) -PassThru -WindowStyle Hidden

Start-Sleep -Seconds 2

Write-Host "Starting backend (PID: $($backendProc.Id)), frontend (PID: $($frontendProc.Id))..."

Wait-ForProcessStable -Proc $backendProc -Tag "Backend" -LogPath $backendOutPath -ErrPath $backendErrPath
$backendConn = Wait-ForListen -Ports @($BackendPort) -TimeoutSeconds $StartupTimeoutSeconds -WatchProcess $backendProc
if (-not $backendConn) {
  throw "Backend did not start on port $BackendPort within $StartupTimeoutSeconds seconds."
}

Wait-ForProcessStable -Proc $frontendProc -Tag "Frontend" -LogPath $frontendOutPath -ErrPath $frontendErrPath
$frontendConn = Wait-ForListen -Ports $FrontendPorts -TimeoutSeconds 60 -WatchProcess $frontendProc
if (-not $frontendConn) {
  throw "Frontend did not start on ports $($FrontendPorts -join ',') within 60 seconds."
}

Write-Host "Backend ready: http://localhost:$($backendConn.LocalPort)/"
Write-Host "Frontend ready: http://localhost:$($frontendConn.LocalPort)/"
