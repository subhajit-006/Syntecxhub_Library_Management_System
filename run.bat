@echo off
REM Batch script to compile and run the Library Management System using javac

echo.
echo ════════════════════════════════════════════════
echo   LIBRARY MANAGEMENT SYSTEM - BUILD SCRIPT
echo ════════════════════════════════════════════════
echo.

setlocal enabledelayedexpansion

REM Set source and output directories
set SOURCE_DIR=src
set BIN_DIR=bin
set PACKAGE_PATH=com\library

REM Create bin directory if it doesn't exist
if not exist %BIN_DIR% mkdir %BIN_DIR%

REM Find all Java files
set JAVA_FILES=
for /r %SOURCE_DIR% %%F in (*.java) do (
    set JAVA_FILES=!JAVA_FILES! "%%F"
)

echo [1] Compiling Java files...
javac -d %BIN_DIR% %JAVA_FILES%

if %ERRORLEVEL% neq 0 (
    echo.
    echo ✗ Compilation failed!
    echo.
    exit /b 1
)

echo ✓ Compilation successful!
echo.

echo [2] Running the application...
echo.

cd %BIN_DIR%
java com.library.Main

echo.
echo ════════════════════════════════════════════════
echo   Application terminated
echo ════════════════════════════════════════════════
echo.
