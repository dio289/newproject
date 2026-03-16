param(
    [string]$DbHost = 'localhost',
    [int]$DbPort = 3306,
    [string]$DbName = 'testdb',
    [string]$DbUsername = 'testuser',
    [string]$DbPassword = 'test123',
    [string]$RedisHost = 'localhost',
    [int]$RedisPort = 6379,
    [int]$ServerPort = 18081
)

$workspace = Split-Path -Parent $PSScriptRoot
$javaHome = 'C:\Program Files\JetBrains\PyCharm 2020.1\jbr'
$mavenHome = Join-Path $workspace 'tools\apache-maven-3.9.9'
$mavenRepo = ((Join-Path $workspace '.m2') -replace '\\', '/')
$mavenCmd = $null

if (Test-Path (Join-Path $mavenHome 'bin\mvn.cmd')) {
    $env:MAVEN_HOME = $mavenHome
    $env:Path = "$mavenHome\bin;$env:Path"
    $mavenCmd = Join-Path $mavenHome 'bin\mvn.cmd'
} else {
    $mavenCommand = Get-Command mvn.cmd -ErrorAction SilentlyContinue
    if (-not $mavenCommand) {
        $mavenCommand = Get-Command mvn -ErrorAction SilentlyContinue
    }
    if (-not $mavenCommand) {
        throw 'Maven was not found. Install Maven or place the portable Maven files under tools\apache-maven-3.9.9.'
    }
    $mavenCmd = $mavenCommand.Source
}

if (Test-Path (Join-Path $javaHome 'bin\java.exe')) {
    $env:JAVA_HOME = $javaHome
    $env:Path = "$javaHome\bin;$env:Path"
} else {
    $javaCommand = Get-Command java.exe -ErrorAction SilentlyContinue
    if (-not $javaCommand) {
        throw 'Java runtime was not found. Install Java 11+ or place the local JBR under the configured path.'
    }
    if (-not $env:JAVA_HOME) {
        $env:JAVA_HOME = Split-Path -Parent (Split-Path -Parent $javaCommand.Source)
    }
}

$env:DB_HOST = $DbHost
$env:DB_PORT = [string]$DbPort
$env:DB_NAME = $DbName
$env:DB_USERNAME = $DbUsername
$env:DB_PASSWORD = $DbPassword
$env:REDIS_HOST = $RedisHost
$env:REDIS_PORT = [string]$RedisPort
$env:SERVER_PORT = [string]$ServerPort

Set-Location (Join-Path $workspace 'backend')
& $mavenCmd "-Dmaven.repo.local=$mavenRepo" spring-boot:run
