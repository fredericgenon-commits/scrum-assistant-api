#!/bin/sh
# Maven Wrapper script
set -e

MAVEN_PROJECTBASEDIR="${MAVEN_BASEDIR:-$(cd "$(dirname "$0")" && pwd)}"
MAVEN_WRAPPER_PROPERTIES="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.properties"
MAVEN_WRAPPER_JAR="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.jar"

if [ -f "$MAVEN_WRAPPER_PROPERTIES" ]; then
  DIST_URL=$(grep 'distributionUrl' "$MAVEN_WRAPPER_PROPERTIES" | cut -d'=' -f2- | tr -d '\r')
  WRAPPER_URL=$(grep 'wrapperUrl' "$MAVEN_WRAPPER_PROPERTIES" | cut -d'=' -f2- | tr -d '\r')
fi

MAVEN_HOME="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven"
MAVEN_CMD="$MAVEN_HOME/bin/mvn"

if [ ! -f "$MAVEN_CMD" ]; then
  echo "Downloading Maven..."
  DIST_FILE="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-dist.zip"
  if command -v curl > /dev/null 2>&1; then
    curl -sL -o "$DIST_FILE" "$DIST_URL"
  elif command -v wget > /dev/null 2>&1; then
    wget -q -O "$DIST_FILE" "$DIST_URL"
  fi
  mkdir -p "$MAVEN_HOME"
  unzip -q -o "$DIST_FILE" -d "$MAVEN_HOME"
  # Move contents from inner directory
  INNER_DIR=$(ls -d "$MAVEN_HOME"/apache-maven-* 2>/dev/null | head -1)
  if [ -n "$INNER_DIR" ] && [ "$INNER_DIR" != "$MAVEN_HOME" ]; then
    mv "$INNER_DIR"/* "$MAVEN_HOME"/
    rmdir "$INNER_DIR"
  fi
  rm -f "$DIST_FILE"
fi

exec "$MAVEN_CMD" "$@"
