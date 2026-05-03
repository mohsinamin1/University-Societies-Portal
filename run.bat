@echo off
REM Batch script to compile and run the On-Campus Societies Management System

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java JDK 8 or later and add it to your PATH
    echo Visit: https://www.oracle.com/java/technologies/downloads/
    pause
    exit /b 1
)

REM Navigate to script directory
cd /d "%~dp0"

echo.
echo ========================================
echo Compiling Java files...
echo ========================================
javac *.java

if errorlevel 1 (
    echo.
    echo ERROR: Compilation failed!
    pause
    exit /b 1
)

echo.
echo ========================================
echo Compilation successful!
echo ========================================
echo.
echo Starting application...
echo.

REM Run the application
java Main

pause
