# PowerShell script to compile and run the On-Campus Societies Management System

# Check if Java is installed
try {
    $javaVersion = java -version 2>&1 | Select-Object -First 1
    Write-Host "Found Java: $javaVersion" -ForegroundColor Green
} catch {
    Write-Host "ERROR: Java is not installed or not in PATH" -ForegroundColor Red
    Write-Host "Please install Java JDK 8 or later"
    Write-Host "Visit: https://www.oracle.com/java/technologies/downloads/"
    Read-Host "Press Enter to exit"
    exit 1
}

# Get the current directory
$scriptDir = Split-Path -Parent -Path $MyInvocation.MyCommand.Definition
Set-Location $scriptDir

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Compiling Java files..." -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan

# Compile all Java files
javac *.java

if ($LASTEXITCODE -ne 0) {
    Write-Host ""
    Write-Host "ERROR: Compilation failed!" -ForegroundColor Red
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Green
Write-Host "Compilation successful!" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green
Write-Host ""
Write-Host "Starting application..." -ForegroundColor Yellow
Write-Host ""

# Run the application
java Main

Read-Host "Press Enter to exit"
