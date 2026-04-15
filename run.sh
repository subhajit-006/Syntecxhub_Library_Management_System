#!/bin/bash

# Shell script to compile and run the Library Management System using javac
# Works on Linux and macOS

echo ""
echo "════════════════════════════════════════════════"
echo "   LIBRARY MANAGEMENT SYSTEM - BUILD SCRIPT"
echo "════════════════════════════════════════════════"
echo ""

# Set source and output directories
SOURCE_DIR="src"
BIN_DIR="bin"
PACKAGE_PATH="com/library"

# Create bin directory if it doesn't exist
mkdir -p "$BIN_DIR"

# Find all Java files
JAVA_FILES=$(find "$SOURCE_DIR" -name "*.java")

echo "[1] Compiling Java files..."

# Compile all Java files
javac -d "$BIN_DIR" $JAVA_FILES

if [ $? -ne 0 ]; then
    echo ""
    echo "✗ Compilation failed!"
    echo ""
    exit 1
fi

echo "✓ Compilation successful!"
echo ""

echo "[2] Running the application..."
echo ""

# Run the application
cd "$BIN_DIR"
java com.library.Main

echo ""
echo "════════════════════════════════════════════════"
echo "   Application terminated"
echo "════════════════════════════════════════════════"
echo ""
