#!/bin/sh
wr="$(cd "$(dirname "$0")" && pwd)"

cd "$wr/amd64" && ./compile.sh
cd "$wr/arm64" && ./compile.sh
cd "$wr/.."

./gradlew :build

