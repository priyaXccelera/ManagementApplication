#!/usr/bin/env bash
set -euo pipefail
SERVER_PORT=57039
mvn package -DskipTests -q
java -jar target/*.jar --server.port=57039
