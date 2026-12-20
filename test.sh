#!/bin/sh
set -eu
cd "$(dirname "$0")"
OUT=$(mktemp -d)
trap 'rm -rf "$OUT"' EXIT
if command -v javac >/dev/null 2>&1; then
  javac --release 11 -d "$OUT" src/dev/inkhome/AppLayout.java tests/dev/inkhome/AppLayoutTest.java
else
  java -m jdk.compiler/com.sun.tools.javac.Main -source 11 -target 11 -d "$OUT" src/dev/inkhome/AppLayout.java tests/dev/inkhome/AppLayoutTest.java
fi
java -cp "$OUT" dev.inkhome.AppLayoutTest
