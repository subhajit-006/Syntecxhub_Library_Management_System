#!/bin/bash

# Shell script to compile the Library Management System using javac
# Works on Linux and macOS (compile only, doesn't run)

echo ""
echo "════════════════════════════════════════════════"
echo "   LIBRARY MANAGEMENT SYSTEM - COMPILE ONLY"
echo "════════════════════════════════════════════════"
echo ""

# Set source and output directories
SOURCE_DIR="src"
BIN_DIR="bin"

# Create bin directory if it doesn't exist
mkdir -p "$BIN_DIR"

# Find all Java files
JAVA_FILES=$(find "$SOURCE_DIR" -name "*.java")

echo "Compiling Java files..."

# Compile all Java files
javac -d "$BIN_DIR" $JAVA_FILES

if [ $? -ne 0 ]; then
    echo ""
    echo "✗ Compilation failed!"
    echo ""
    exit 1
fi

echo ""
echo "✓ Compilation successful!"
echo ""
echo "All class files are generated in the 'bin' directory."
echo ""
echo "To run the application, execute:"
echo "  cd bin"
echo "  java com.library.Main"
echo ""
