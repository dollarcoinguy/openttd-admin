# openttd-admin

[![Release](https://img.shields.io/badge/release-2.0.0--jgrpp--0.74.0-blue.svg)](CHANGELOG.md)
[![OpenTTD](https://img.shields.io/badge/OpenTTD-jgrpp--0.74.0-blue.svg)](https://github.com/JGRennison/OpenTTD-patches)
[![Java 25](https://img.shields.io/badge/Java-25-orange.svg)](https://adoptium.net/)
[![Gradle](https://img.shields.io/badge/Gradle-9.9.4-green?style=flat)](https://gradle.org)

A Java library for the OpenTTD admin port. See [CHANGELOG.md](CHANGELOG.md) for the release history.

No GameScript is bundled. Install one on the server to use the GameScript calls:
[RemoteGS](https://github.com/BasicBeluga/RemoteGS) for `RemoteGSJson`, or AdminCmd for `GSExecutor`
requests and the goal and town commands.

Build: `gradle jar` → `build/libs/openttd-admin.jar` (no dependencies inside; see
`../openttd-robot/lib` for the runtime jars).

Usage, against a running dedicated server (admin port 3977):

```
java -cp ".:build/libs/openttd-admin.jar:/home/eric/www/openttd-robot/lib/gson-2.2.2.jar:/home/eric/www/openttd-robot/lib/slf4j-api-1.6.6.jar:/home/eric/www/openttd-robot/lib/slf4j-log4j12-1.6.6.jar:/home/eric/www/openttd-robot/lib/log4j-1.2.17.jar" \
  com.openttd.demo.OpenttdAdminConsole <admin_password>
```

The leading `.` is required: log4j 1.2 reads `log4j.xml` from the classpath, which is the repo root.
