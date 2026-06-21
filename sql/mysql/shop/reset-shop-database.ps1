param(
    [string]$ConfigPath = "",
    [string]$MysqlExe = "mysql",
    [switch]$Force,
    [switch]$DryRun,
    [switch]$AllowNonLocalhost
)

$ErrorActionPreference = "Stop"

function Resolve-RepoRoot {
    $scriptDir = Split-Path -Parent $PSCommandPath
    return (Resolve-Path (Join-PathSegments $scriptDir ".." ".." "..")).Path
}

function Join-PathSegments {
    param(
        [Parameter(Mandatory = $true)]
        [string]$Base,
        [Parameter(ValueFromRemainingArguments = $true)]
        [string[]]$Children
    )

    $result = $Base
    foreach ($child in $Children) {
        $result = Join-Path $result $child
    }
    return $result
}

function Read-LocalDatasourceConfig {
    param([string]$Path)

    $content = Get-Content -Path $Path -Encoding UTF8
    $urlLine = $content | Where-Object { $_ -match "^\s*url:\s*jdbc:mysql://" -and $_ -notmatch "^\s*#" } | Select-Object -First 1
    $usernameLine = $content | Where-Object { $_ -match "^\s*username:\s*" -and $_ -notmatch "^\s*#" } | Select-Object -First 1
    $passwordLine = $content | Where-Object { $_ -match "^\s*password:\s*" -and $_ -notmatch "^\s*#" } | Select-Object -First 1

    if (-not $urlLine -or -not $usernameLine -or -not $passwordLine) {
        throw "Cannot read MySQL datasource from $Path"
    }

    $jdbcUrl = (($urlLine -replace "^\s*url:\s*", "") -split "\s+#")[0].Trim()
    $username = (($usernameLine -replace "^\s*username:\s*", "") -split "\s+#")[0].Trim()
    $password = (($passwordLine -replace "^\s*password:\s*", "") -split "\s+#")[0].Trim()

    if ($jdbcUrl -match "^jdbc:mysql://([^:/?]+)(?::(\d+))?/([^?]+)") {
        return [pscustomobject]@{
            Host = $Matches[1]
            Port = if ($Matches[2]) { $Matches[2] } else { "3306" }
            Database = $Matches[3]
            Username = $username
            Password = $password
            JdbcUrl = $jdbcUrl
        }
    } else {
        throw "Unsupported JDBC URL: $jdbcUrl"
    }
}

function ConvertTo-ProcessArgument {
    param([AllowNull()][string]$Argument)

    if ($null -eq $Argument -or $Argument.Length -eq 0) {
        return '""'
    }
    if ($Argument -notmatch '[\s"]') {
        return $Argument
    }

    $result = '"'
    $backslashes = 0
    foreach ($char in $Argument.ToCharArray()) {
        if ($char -eq '\') {
            $backslashes++
        } elseif ($char -eq '"') {
            if ($backslashes -gt 0) {
                $result += ('\' * ($backslashes * 2 + 1))
            } else {
                $result += '\'
            }
            $result += '"'
            $backslashes = 0
        } else {
            if ($backslashes -gt 0) {
                $result += ('\' * $backslashes)
                $backslashes = 0
            }
            $result += $char
        }
    }
    if ($backslashes -gt 0) {
        $result += ('\' * ($backslashes * 2))
    }
    $result += '"'
    return $result
}

function Get-MysqlArgs {
    param([object]$Db)

    return @(
        "--host=$($Db.Host)"
        "--port=$($Db.Port)"
        "--user=$($Db.Username)"
        "--password=$($Db.Password)"
        "--database=$($Db.Database)"
        "--default-character-set=utf8mb4"
        "--binary-mode"
    )
}

function Invoke-MysqlBytes {
    param(
        [object]$Db,
        [byte[]]$InputBytes,
        [string]$Description
    )

    $mysqlArgs = Get-MysqlArgs -Db $Db
    $processInfo = New-Object System.Diagnostics.ProcessStartInfo
    $processInfo.FileName = $MysqlExe
    $processInfo.Arguments = ($mysqlArgs | ForEach-Object { ConvertTo-ProcessArgument $_ }) -join " "
    $processInfo.UseShellExecute = $false
    $processInfo.RedirectStandardInput = $true
    $processInfo.RedirectStandardOutput = $true
    $processInfo.RedirectStandardError = $true

    $process = New-Object System.Diagnostics.Process
    $process.StartInfo = $processInfo
    [void]$process.Start()
    $process.StandardInput.BaseStream.Write($InputBytes, 0, $InputBytes.Length)
    $process.StandardInput.Close()
    $stdout = $process.StandardOutput.ReadToEnd()
    $stderr = $process.StandardError.ReadToEnd()
    $process.WaitForExit()

    if (-not [string]::IsNullOrEmpty($stdout)) {
        Write-Host -NoNewline $stdout
    }
    if (-not [string]::IsNullOrEmpty($stderr)) {
        [Console]::Error.Write($stderr)
    }
    if ($process.ExitCode -ne 0) {
        throw "mysql failed with exit code $($process.ExitCode) while executing $Description"
    }
}

function Invoke-MysqlFile {
    param(
        [object]$Db,
        [string]$SqlFile
    )

    $bytes = [System.IO.File]::ReadAllBytes($SqlFile)
    Invoke-MysqlBytes -Db $Db -InputBytes $bytes -Description $SqlFile
}

function Invoke-MysqlText {
    param(
        [object]$Db,
        [string]$Sql
    )

    $bytes = (New-Object System.Text.UTF8Encoding $false).GetBytes($Sql)
    Invoke-MysqlBytes -Db $Db -InputBytes $bytes -Description "inline SQL"
}

function Record-InitialVersion {
    param(
        [object]$Db,
        [string]$SqlFile
    )

    $scriptName = Split-Path -Leaf $SqlFile
    if ($scriptName -notmatch "^V([0-9]+(?:\.[0-9]+)*)__") {
        throw "Cannot parse version from SQL script name: $scriptName"
    }
    $version = $Matches[1]
    $checksum = (Get-FileHash -LiteralPath $SqlFile -Algorithm SHA256).Hash.ToLowerInvariant()
    $versionSql = @"
INSERT INTO shop_schema_version(version, script_name, checksum, status, executed_time,
    execution_millis, error_message, creator, create_time, updater, update_time, deleted)
VALUES ('$version', '$scriptName', '$checksum', 20, NOW(), 0, NULL, 'reset-script', NOW(), 'reset-script', NOW(), b'0')
ON DUPLICATE KEY UPDATE
    script_name = VALUES(script_name),
    checksum = VALUES(checksum),
    status = VALUES(status),
    executed_time = VALUES(executed_time),
    execution_millis = VALUES(execution_millis),
    error_message = NULL,
    updater = 'reset-script',
    update_time = NOW(),
    deleted = b'0';
"@
    Invoke-MysqlText -Db $Db -Sql $versionSql
}

function Ensure-ShopVersionTable {
    param(
        [object]$Db,
        [string]$SqlFile
    )

    Invoke-MysqlFile -Db $Db -SqlFile $SqlFile
}

$repoRoot = Resolve-RepoRoot
if ([string]::IsNullOrWhiteSpace($ConfigPath)) {
    $ConfigPath = Join-PathSegments $repoRoot "yudao-server" "src" "main" "resources" "application-local.yaml"
}
$ConfigPath = (Resolve-Path $ConfigPath).Path
$resetSqlPath = (Resolve-Path (Join-PathSegments $repoRoot "sql" "mysql" "shop" "reset-shop-database.sql")).Path
$versionSqlPath = (Resolve-Path (Join-PathSegments $repoRoot "sql" "mysql" "shop" "create-shop-schema-version.sql")).Path
$initSqlPath = (Resolve-Path (Join-PathSegments $repoRoot "yudao-module-shop" "src" "main" "resources" "db" "shop" "mysql" "V1.0.0__init_shop_schema.sql")).Path
$db = Read-LocalDatasourceConfig -Path $ConfigPath

$isLocalhost = $db.Host -in @("127.0.0.1", "localhost", "::1")
if (-not $isLocalhost -and -not $AllowNonLocalhost) {
    throw "Refuse to reset non-localhost MySQL host '$($db.Host)'. Use -AllowNonLocalhost only if you are sure."
}

Write-Host "Target database: $($db.Host):$($db.Port)/$($db.Database)"
Write-Host "Config: $ConfigPath"
Write-Host "Reset SQL: $resetSqlPath"
Write-Host "Version SQL: $versionSqlPath"
Write-Host "Init SQL: $initSqlPath"

if ($DryRun) {
    Write-Host ""
    Write-Host "[DryRun] Reset SQL file content:"
    Get-Content -LiteralPath $resetSqlPath -Raw -Encoding UTF8 | Write-Host
    Write-Host "[DryRun] Init SQL will be applied after reset."
    Write-Host "[DryRun] Version table SQL will be applied after init."
    return
}

if (-not $Force) {
    Write-Host ""
    Write-Host "This will delete all Shop tables and Shop menus in database '$($db.Database)'."
    $confirm = Read-Host "Type the database name to continue"
    if ($confirm -ne $db.Database) {
        throw "Cancelled. Input did not match database name."
    }
}

Invoke-MysqlFile -Db $db -SqlFile $resetSqlPath
Invoke-MysqlFile -Db $db -SqlFile $initSqlPath
Ensure-ShopVersionTable -Db $db -SqlFile $versionSqlPath
Record-InitialVersion -Db $db -SqlFile $initSqlPath

Write-Host ""
Write-Host "Shop database reset completed."
Write-Host "Business data is empty; Shop menus, default settings, and default point rule were initialized."
