#!/bin/sh
set -e

GRADLE_VERSION="${GRADLE_VERSION:-8.11.1}"
GRADLE_HOME_DIR="${HOME}/.gradle/wrapper/dists/gradle-${GRADLE_VERSION}-bin"

if ! command -v gradle >/dev/null 2>&1; then
    mkdir -p "${GRADLE_HOME_DIR}"
    ZIP_PATH="/tmp/gradle-${GRADLE_VERSION}-bin.zip"
    curl -fsSL "https://services.gradle.org/distributions/gradle-${GRADLE_VERSION}-bin.zip" -o "${ZIP_PATH}"
    unzip -qo "${ZIP_PATH}" -d "${GRADLE_HOME_DIR}"
    GRADLE_BIN="$(find "${GRADLE_HOME_DIR}" -maxdepth 3 -type f -name gradle | head -n 1)"
    exec "${GRADLE_BIN}" "$@"
fi

exec gradle "$@"
