# Set JAVA_HOME so Maven can find the JDK. Run before mvn: . .\set-java-home.ps1
$paths = @(
    "C:\Program Files\Eclipse Adoptium\jdk-8*",
    "C:\Program Files\Eclipse Adoptium\jdk-17*",
    "C:\Program Files\Java\jdk-8*",
    "C:\Program Files\Java\jdk-17*",
    "C:\Program Files\Microsoft\jdk-8*",
    "C:\Program Files\Microsoft\jdk-17*"
)
foreach ($p in $paths) {
    $dir = Get-Item $p -ErrorAction SilentlyContinue | Select-Object -First 1
    if ($dir -and (Test-Path "$($dir.FullName)\bin\javac.exe")) {
        $env:JAVA_HOME = $dir.FullName
        Write-Host "JAVA_HOME = $env:JAVA_HOME" -ForegroundColor Green
        & "$env:JAVA_HOME\bin\javac" -version
        return
    }
}
Write-Host "No JDK found. Install one (e.g. run .\install-jdk.ps1) or set JAVA_HOME manually." -ForegroundColor Red
