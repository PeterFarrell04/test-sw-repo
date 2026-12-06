# DEV-02 fixes

Checked the README against all four flagged problems. All of them were already fixed in 5ccc4f6, and I confirmed each one against the repo:

- **Leaked credentials:** gone. `devadmin` and the Atlas URI no longer appear anywhere in the README. Every example now uses `mongodb://localhost:27017/test-sw-repo`, and `.env` is in `.gitignore`. **Still to do:** the password is in git history (dc063bc), so the Atlas owner needs to rotate it.
- **Config:** the README points to `application.yaml` with nested keys (`spring.mongodb.uri: ${MONGO_DB_URI}`), which matches the real file. There is no mention of `application.properties` any more.
- **Gradle wrapper:** every build, run and test command uses `./gradlew` / `gradlew.bat`. System Gradle is no longer listed as a prerequisite.
- **Java version:** JDK 21, which matches `languageVersion = JavaLanguageVersion.of(21)` in `build.gradle.kts`.

**No code changes:** the review asked for fixes in `UserService.kt` (deleteUser 404, getUser), `UserController.kt` (wildcard import, id-mismatch check) and `UserServiceTests.kt`. None of that code exists on this branch. `UserController` only has `POST /api/users` and there is no `UserServiceTests.kt`. DEV-02 is a README-only ticket, so building delete/get/update endpoints here would be scope creep. That work belongs on its own ticket.

I didn't run the build because only docs changed.
