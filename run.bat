@echo off
echo Data Visualization Tool
echo ======================
echo.

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 11 or higher from: https://adoptium.net/
    pause
    exit /b 1
)

REM Check if Maven is installed
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo WARNING: Maven is not installed or not in PATH
    echo.
    echo To install Maven:
    echo 1. Download from: https://maven.apache.org/download.cgi
    echo 2. Extract to a directory (e.g., C:\Program Files\Apache\maven)
    echo 3. Add the bin directory to your PATH environment variable
    echo.
    echo Alternatively, you can use an IDE like IntelliJ IDEA or Eclipse
    echo which have built-in Maven support.
    echo.
    pause
    exit /b 1
)

echo Building and running the application...
echo.

REM Clean and compile
echo Step 1: Cleaning previous builds...
mvn clean

echo Step 2: Compiling the project...
mvn compile

if %errorlevel% neq 0 (
    echo ERROR: Compilation failed
    pause
    exit /b 1
)

echo Step 3: Running the application...
mvn javafx:run

if %errorlevel% neq 0 (
    echo ERROR: Failed to run the application
    pause
    exit /b 1
)

pause
