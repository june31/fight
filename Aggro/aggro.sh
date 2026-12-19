#!/usr/bin/env bash
# Aggro launcher (Linux / macOS). Compiles Aggro when its sources changed, then runs it.
#
#   ./aggro.sh <selected file>     aggregate a main class (what F12 does in Eclipse)
#   ./aggro.sh --check [filter]    non-regression check on the Tools_Test examples
#
# Requires a JDK. JavaParser is taken from target/dependency (mvn package) or ~/.m2.
set -euo pipefail
cd "$(dirname "$(readlink -f "$0")")"

JAVAPARSER=javaparser-core-3.25.7.jar
JP=target/dependency/$JAVAPARSER
[ -f "$JP" ] || JP=$HOME/.m2/repository/com/github/javaparser/javaparser-core/3.25.7/$JAVAPARSER
if [ ! -f "$JP" ]; then
	echo "$JAVAPARSER not found: run 'mvn package' once in the Aggro project." >&2
	exit 2
fi

STAMP=target/.aggro-build
if [ ! -f "$STAMP" ] || [ -n "$(find src aggro.sh -newer "$STAMP" -print -quit)" ]; then
	mkdir -p target/classes target/test-classes
	javac -nowarn --release 17 -encoding UTF-8 -cp "$JP" -d target/classes $(find src/main/java -name '*.java')
	javac -nowarn --release 17 -encoding UTF-8 -cp "$JP:target/classes" -d target/test-classes $(find src/test/java -name '*.java')
	touch "$STAMP"
fi

CP="target/classes:target/test-classes:$JP"
if [ "${1:-}" = "--check" ]; then
	shift
	exec java -cp "$CP" pro.juin.aggro.AggroCheck "$@"
fi
exec java -cp "$CP" pro.juin.aggro.Aggro "$@"
