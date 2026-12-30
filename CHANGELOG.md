# Changelog

All notable changes to this project will be documented in this file.

## [2.0.0-jgrpp-0.74.0] - 2026-12-29

Rebuilds the JGR Patch Pack line on upstream's OpenTTD 15.3 protocol work, targets `jgrpp-0.74.0`, and stops bundling a GameScript.

### Added
- Compatibility with OpenTTD JGR Patch Pack `jgrpp-0.74.0`.
- `GSJsonRequest`, which gives goal and town commands a request id so their replies can be matched.
- Offline admin protocol tests that run against an in-JVM fake server, and a separate `integrationTest` task for tests that need a real server.
- Integration tests that send RemoteGS calls for news, company finances, industries, objects, trees and towns.
- `JGRPP_HOST`, `JGRPP_ADMIN_PASSWORD` and `JGRPP_ADMIN_PORT` supplied to Gradle test tasks by the Keyglass CLI (`-Pkeyglass.executable=<path>` selects another executable).

### Changed
- **Breaking:** the bundled GameScript (`src/squirrel/`) and the `buildGameScript` task are removed. Install a compatible GameScript on the server separately: RemoteGS for `RemoteGSJson` calls, AdminCmd for `GSExecutor` requests and the goal and town commands.
- **Breaking:** the only logging dependency exported to consumers is `slf4j-api`; `log4j-core` and `slf4j-reload4j` are no longer exported, so consumers must supply their own binding.
- Java toolchain moved from 27 to 25 (Adoptium).
- Upgraded Gradle wrapper to version 9.9.4.
- Upgraded project dependencies:
  - `org.slf4j:slf4j-api` to `2.0.20`
  - `com.google.guava:guava` to `33.8.0-jre`
  - `com.google.code.gson:gson` to `2.15.0`
  - `org.junit.jupiter:junit-jupiter` to `6.1.3`
- Removed the Spotless and `git-sensitive-semantic-versioning` plugins and the Ant build.

### Fixed
- Command logging packets are decoded with the packet id and layout used by OpenTTD 15.3.
- `GameInfo.getVersion()` reports the admin protocol version instead of always returning 0.
- Unsigned 64-bit values above 2^32 and UTF-8 strings are read correctly.
- The end of an RCON reply no longer also raises a console event, and company statistics now raise a company event.
- Requesting an unsupported update frequency falls back to one the server advertises, instead of causing the server to close the connection.
- GameScript replies without a known request id are ignored instead of throwing a `NullPointerException`.

## [1.0.0-jgrpp-0.73.4] - 2026-10-20

### Added
- Integrated Renewed Village Growth (RVG bigy-fork) and Peaks & Troughs gameplay mechanics with RemoteGS Admin Port capabilities into bundled GameScript (`src/squirrel/`).
- Modular GameScript subsystems for cargo management, industry chains, town growth rules, company statistics, dynamic subsidies, and story book pages.
- Industry NewGRF compatibility sets including FIRS, XIS, AXIS, ITI, OTIS, PIRS, Real Industries, and Default Industries Plus.
- Multi-language localization support across 11 languages (Czech, French, Galician, German, Japanese, Polish, Russian, Simplified Chinese, Slovak, Traditional Chinese, Ukrainian).
- Configurable settings for town growth requirements, cargo randomization, difficulty scaling factor, town signs, and local authority rating ("Eternal Love").
- Patched changes to cargos in FIRS 5 and ITI.

## [0.1.0-jgrpp-0.73.4] - 2026-10-13

### Added
- Compatibility and protocol support for OpenTTD JGR Patch Pack (`jgrpp-0.73.4`).
- Bundled RemoteGS GameScript (`src/squirrel/`) modified for compatibility with modern OpenTTD versions, including Squirrel bindings generation script (`gen_api_binding.py`), symbol tables (`symbols.nut`), and packaging tool (`make_tar.py`).
- Java JSON model classes `RemoteGSJson` and `JsonStringParameter` for GameScript admin interaction via JSON payloads.
- Constants `CompanyID`, `GSNews`, and `TestMode`.
- `NOTICE` file providing third-party attribution for bundled RemoteGS and upstream Openttd-admin modified for `jgrpp-0.73.4`.
- Git semantic versioning plugin (`git-sensitive-semantic-versioning`).
- Badges and attribution documentation in `README.md`.

## [Pre-alpha] - 2026-10-13

### Added
- Java 27 Adoptium toolchain integration (`.sdkmanrc`, `build.gradle`).
- Diffplug Spotless plugin (v8.10.4) for automated code style enforcement and formatting.
- Foojay toolchain resolver convention in `settings.gradle`.

### Changed
- Upgraded Gradle wrapper to version 9.9.0-milestone-2.
- Upgraded project dependencies:
  - `org.apache.logging.log4j:log4j-core` to `2.26.1`
  - `org.slf4j:slf4j-api` and `org.slf4j:slf4j-reload4j` to `2.0.18`
  - `com.google.guava:guava` to `32.0.1-jre`
  - `com.google.code.gson:gson` to `2.8.9`
- Modernized GameScript builder task (`buildGameScript`) to invoke `python3`.
- Modernized Java source code with pattern matching for `instanceof` and improved type safety.
- Re-formatted entire codebase according to Spotless Java formatting rules.

### Fixed
- Fixed typo in disconnection log messages ("disconneting" -> "disconnecting").
