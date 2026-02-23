# Install Eclipse Temurin JDK 8 (matches your project's Java 1.8)
# Run in PowerShell: .\install-jdk.ps1
# You may need to run as Administrator, or allow winget to elevate.

$ErrorActionPreference = 'Stop'
$ProgressPreference = 'SilentlyContinue'

Write-Host "Installing Eclipse Temurin JDK 8..." -ForegroundColor Cyan
Write-Host ""

# Install JDK 8 via winget (accepts agreements for non-interactive install)
$result = winget install -e --id EclipseAdoptium.Temurin.8.JDK --accept-package-agreements --accept-source-agreements 2>&1

if ($LASTEXITCODE -ne 0) {
    Write-Host "JDK 8 not found in winget. Trying JDK 17 LTS..." -ForegroundColor Yellow
    winget install -e --id EclipseAdoptium.Temurin.17.JDK --accept-package-agreements --accept-source-agreements
}

Write-Host ""
Write-Host "Finding JDK installation..." -ForegroundColor Cyan

# Common install locations for Temurin
$possiblePaths = @(
    "${env:ProgramFiles}\Eclipse Adoptium\jdk-8*",
    "${env:ProgramFiles}\Eclipse Adoptium\jdk-17*",
    "${env:ProgramFiles}\Microsoft\jdk-8*",
    "${env:ProgramFiles}\Microsoft\jdk-17*"
)

$jdkPath = $null
foreach ($pattern in $possiblePaths) {
    $found = Get-Item $pattern -ErrorAction SilentlyContinue | Select-Object -First 1
    if ($found) {
        $jdkPath = $found.FullName
        break
    }
}

if ($jdkPath) {
    Write-Host "JDK found at: $jdkPath" -ForegroundColor Green
    Write-Host ""
    Write-Host "Set JAVA_HOME for this session:" -ForegroundColor Yellow
    Write-Host "  `$env:JAVA_HOME = `"$jdkPath`"" -ForegroundColor White
    Write-Host ""
    Write-Host "To set permanently: System Properties -> Environment Variables -> New system variable JAVA_HOME = $jdkPath" -ForegroundColor Yellow
    Write-Host ""
    # Set for current session
    $env:JAVA_HOME = $jdkPath
    & "$jdkPath\bin\javac" -version
    Write-Host ""
    Write-Host "You can now run: mvn compile exec:java" -ForegroundColor Green
} else {
    Write-Host "JDK was installed but path not detected. Please set JAVA_HOME manually." -ForegroundColor Yellow
    Write-Host "Look in: $env:ProgramFiles\Eclipse Adoptium\" -ForegroundColor White
}
