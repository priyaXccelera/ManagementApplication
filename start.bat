@echo off
set SERVER_PORT=57039
call mvn package -DskipTests -q
java -jar target\*.jar --server.port=57039
