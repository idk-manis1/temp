#!/bin/bash
# ──────────────────────────────────────────────────────────────
# download-driver.sh
# Downloads the MySQL Connector/J 8.3.0 JAR into the lib/ folder.
# Run this ONCE before your first docker-compose up --build.
# ──────────────────────────────────────────────────────────────

set -e

LIB_DIR="lib"
JAR_NAME="mysql-connector-j-8.3.0.jar"
DOWNLOAD_URL="https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.3.0/${JAR_NAME}"

echo "📦 Creating lib/ directory..."
mkdir -p "$LIB_DIR"

echo "⬇️  Downloading MySQL Connector/J 8.3.0..."
curl -L "$DOWNLOAD_URL" -o "${LIB_DIR}/${JAR_NAME}"

echo "✅ Downloaded to ${LIB_DIR}/${JAR_NAME}"
echo "🚀 You can now run:  docker-compose up --build"
