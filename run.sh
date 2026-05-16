#!/bin/bash
set -e

# Compile and run the Shopping Cart System
# Usage: ./run.sh

echo "[INFO] Compiling..."
javac *.java

echo "[INFO] Running..."
java ShoppingMain
