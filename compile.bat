@echo off
REM Batch script to compile the Library Management System using javac

echo.
echo ════════════════════════════════════════════════
echo   LIBRARY MANAGEMENT SYSTEM - COMPILE ONLY
echo ════════════════════════════════════════════════
echo.

setlocal enabledelayedexpansion

REM Set source and output directories
set SOURCE_DIR=src
set BIN_DIR=bin

REM Create bin directory if it doesn't exist
if not exist %BIN_DIR% mkdir %BIN_DIR%

REM Find all Java files
set JAVA_FILES=
for /r %SOURCE_DIR% %%F in (*.java) do (
    set JAVA_FILES=!JAVA_FILES! "%%F"
)

echo Compiling Java files...
javac -d %BIN_DIR% %JAVA_FILES%

if %ERRORLEVEL% neq 0 (
    echo.
    echo ✗ Compilation failed!
    echo.
    pause
    exit /b 1
)

echo.
echo ✓ Compilation successful!
echo.
echo All class files are generated in the 'bin' directory.
echo.
echo To run the application, execute:
echo   cd bin
echo   java com.library.Main
echo.
