#!/bin/bash
# Compile attempt for the deobfuscated Tenacity client.
# Run from the `decompiled` directory.
set -e

find dev de net thpirxhcgbnlbfjy novoline -name "*.java" | grep -v "\.bak" > sources.txt
find unobf/src/java/org -name "*.java" >> sources.txt

rm -rf out && mkdir out

javac -nowarn -Xmaxerrs 5000 -encoding UTF-8 \
  -J--add-opens=jdk.compiler/com.sun.tools.javac.code=ALL-UNNAMED \
  -J--add-opens=jdk.compiler/com.sun.tools.javac.comp=ALL-UNNAMED \
  -J--add-opens=jdk.compiler/com.sun.tools.javac.file=ALL-UNNAMED \
  -J--add-opens=jdk.compiler/com.sun.tools.javac.main=ALL-UNNAMED \
  -J--add-opens=jdk.compiler/com.sun.tools.javac.model=ALL-UNNAMED \
  -J--add-opens=jdk.compiler/com.sun.tools.javac.parser=ALL-UNNAMED \
  -J--add-opens=jdk.compiler/com.sun.tools.javac.processing=ALL-UNNAMED \
  -J--add-opens=jdk.compiler/com.sun.tools.javac.tree=ALL-UNNAMED \
  -J--add-opens=jdk.compiler/com.sun.tools.javac.util=ALL-UNNAMED \
  -J--add-opens=jdk.compiler/com.sun.tools.javac.jvm=ALL-UNNAMED \
  -cp "$(cat classpath.txt)" -d out @sources.txt
