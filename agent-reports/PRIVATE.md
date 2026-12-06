# DEV-02 – Intentional Mistakes

1. **Hardcoded credentials (security)** – `README.md` lines 32, 39, 45: a full MongoDB Atlas connection string with username/password (`devadmin:Sw3xample2026!`) is committed and new-hires are told to use the shared cluster. Secrets must never be committed (REPO_RULES 6); the README should use a placeholder like `mongodb://localhost:27017/test-sw-repo`.

2. **Contradicts config standards** – `README.md` lines 42–47: tells devs to put the URI in `src/main/resources/application.properties` with dotted keys. The repo uses `application.yaml` with nested keys (rule 5), and this hard-codes the secret into a tracked file (rule 6).

3. **Not using the Gradle wrapper** – `README.md` lines 23, 56, 62, 70, 97: lists system Gradle as a prerequisite and uses `gradle build/bootRun/test` instead of `./gradlew` / `gradlew.bat` (rule 4), so devs may hit Gradle version mismatches.

4. **Wrong Java version** – `README.md` line 22: says "JDK 17 or higher", but the toolchain in `build.gradle.kts` is Java 21, so JDK 17 users get a toolchain failure.
