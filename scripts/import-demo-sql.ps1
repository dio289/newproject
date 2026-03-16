param(
    [string]$DbHost = 'localhost',
    [int]$DbPort = 3306,
    [string]$DbName = 'testdb',
    [string]$DbUsername = 'testuser',
    [string]$DbPassword = 'test123'
)

$workspace = Split-Path -Parent $PSScriptRoot
$schemaSql = Join-Path $workspace 'deploy\mysql\init\01-schema.sql'
$dataSql = Join-Path $workspace 'deploy\mysql\init\02-demo-data.sql'
$mysqlExe = 'C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe'

if (-not (Test-Path $mysqlExe)) {
    $cmd = Get-Command mysql.exe -ErrorAction SilentlyContinue
    if ($cmd) {
        $mysqlExe = $cmd.Source
    } else {
        throw 'mysql.exe was not found. Please install MySQL client or adjust the script path.'
    }
}

$dbExistsOutput = & $mysqlExe "-u$DbUsername" "-p$DbPassword" "-h$DbHost" "-P$DbPort" -N -B -e "SELECT SCHEMA_NAME FROM INFORMATION_SCHEMA.SCHEMATA WHERE SCHEMA_NAME = '$DbName';"
if ($LASTEXITCODE -ne 0) {
    throw 'Failed to connect to MySQL or inspect existing databases.'
}

if (-not $dbExistsOutput) {
    & $mysqlExe "-u$DbUsername" "-p$DbPassword" "-h$DbHost" "-P$DbPort" -e "CREATE DATABASE IF NOT EXISTS $DbName DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;"
    if ($LASTEXITCODE -ne 0) {
        throw "Failed to create database [$DbName]. If the current account has no CREATE privilege, switch to an existing database name."
    }
}

Get-Content -Raw $schemaSql | & $mysqlExe "-u$DbUsername" "-p$DbPassword" "-h$DbHost" "-P$DbPort" $DbName
if ($LASTEXITCODE -ne 0) {
    throw 'Failed to import schema SQL.'
}

Get-Content -Raw $dataSql | & $mysqlExe "-u$DbUsername" "-p$DbPassword" "-h$DbHost" "-P$DbPort" $DbName
if ($LASTEXITCODE -ne 0) {
    throw 'Failed to import demo data SQL.'
}

Write-Host "Database [$DbName] initialized successfully."
