# Maven Installation Script for Data Visualization Tool (User Directory)
Write-Host "Installing Maven for Data Visualization Tool..." -ForegroundColor Green
Write-Host "================================================" -ForegroundColor Green

# Check if Maven is already installed
try {
    $mavenVersion = mvn -version 2>$null
    if ($mavenVersion) {
        Write-Host "Maven is already installed!" -ForegroundColor Yellow
        Write-Host $mavenVersion
        Write-Host "You can now run: mvn javafx:run" -ForegroundColor Green
        exit 0
    }
} catch {
    # Maven not found, continue with installation
}

# Create installation directory in user's home
$installDir = "$env:USERPROFILE\maven"
$mavenDir = "$installDir\apache-maven-3.9.6"

Write-Host "Creating installation directory..." -ForegroundColor Cyan
if (!(Test-Path $installDir)) {
    New-Item -ItemType Directory -Path $installDir -Force | Out-Null
}

# Download Maven
$mavenUrl = "https://archive.apache.org/dist/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.zip"
$zipFile = "$env:TEMP\maven.zip"

Write-Host "Downloading Maven 3.9.6..." -ForegroundColor Cyan
try {
    Invoke-WebRequest -Uri $mavenUrl -OutFile $zipFile -UseBasicParsing
    Write-Host "Download completed!" -ForegroundColor Green
} catch {
    Write-Host "Failed to download Maven. Please download manually from:" -ForegroundColor Red
    Write-Host "https://maven.apache.org/download.cgi" -ForegroundColor Yellow
    Write-Host "Then extract to: $installDir" -ForegroundColor Yellow
    exit 1
}

# Extract Maven
Write-Host "Extracting Maven..." -ForegroundColor Cyan
try {
    Expand-Archive -Path $zipFile -DestinationPath $installDir -Force
    Write-Host "Extraction completed!" -ForegroundColor Green
} catch {
    Write-Host "Failed to extract Maven." -ForegroundColor Red
    exit 1
}

# Add to PATH for current session
Write-Host "Adding Maven to PATH for current session..." -ForegroundColor Cyan
$mavenBinPath = "$mavenDir\bin"
$env:PATH = "$env:PATH;$mavenBinPath"

# Test Maven
Write-Host "Testing Maven installation..." -ForegroundColor Cyan
try {
    $mavenVersion = mvn -version
    Write-Host "Maven installed successfully!" -ForegroundColor Green
    Write-Host $mavenVersion
} catch {
    Write-Host "Maven installation test failed." -ForegroundColor Red
    exit 1
}

# Clean up
Remove-Item $zipFile -Force -ErrorAction SilentlyContinue

Write-Host ""
Write-Host "Maven installation completed!" -ForegroundColor Green
Write-Host "================================================" -ForegroundColor Green
Write-Host "Maven is now available in this session." -ForegroundColor Yellow
Write-Host ""
Write-Host "You can now run:" -ForegroundColor Cyan
Write-Host "mvn javafx:run" -ForegroundColor White
Write-Host ""
Write-Host "Or build the project:" -ForegroundColor Cyan
Write-Host "mvn clean compile" -ForegroundColor White
Write-Host "mvn package" -ForegroundColor White
Write-Host ""
Write-Host "Note: Maven is installed in: $mavenDir" -ForegroundColor Gray
Write-Host "To make it permanent, add this to your PATH: $mavenBinPath" -ForegroundColor Gray
Write-Host ""
Write-Host "Press any key to continue..." -ForegroundColor Gray
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
