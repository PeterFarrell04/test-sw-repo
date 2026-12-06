# DEV-02 fixes

Reworked the README setup sections so new-hires can actually run the repo:

- **Removed the leaked MongoDB Atlas credentials** (3 places). `MONGO_DB_URI` example is now `mongodb://localhost:27017/test-sw-repo`, plus a note to never commit real secrets. The old `devadmin` password is still in git history (commit dc063bc) so it **must be rotated** - editing the README doesn't un-leak it.
- **Dropped the `application.properties` advice.** Config lives in `application.yaml` (nested keys) and already reads `${MONGO_DB_URI}`; README now shows that and explains how to set the variable in bash/PowerShell/IDE. Also noted that Spring Boot doesn't auto-load `.env`.
- **Gradle wrapper only.** Removed system Gradle from prerequisites; all `gradle build/bootRun/test` commands now `./gradlew ...` / `gradlew.bat ...`, including the "Implementing Features" checklist.
- **Java version** corrected to JDK 21 to match the toolchain in `build.gradle.kts`.
- Noted that tests also need `MONGO_DB_URI` set (context-load test).

Not verified by running the build - doc-only change.
