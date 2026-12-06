Thanks for catching these - all three are fixed in the latest commit:

1. JDK is now 21, matching the toolchain in `build.gradle.kts`.
2. Credentials are gone; the example is a local placeholder (`mongodb://localhost:27017/test-sw-repo`). I also removed the suggestion to paste the URI into `application.properties` - we use `application.yaml`, which already reads `${MONGO_DB_URI}`.
3. All commands now use the wrapper (`./gradlew` / `gradlew.bat`), and system Gradle is no longer listed as a prerequisite.

One correction on point 2: the URI was in the README, not the database. And agreed that it needs rotating. Removing it from the README doesn't remove it from git history (dc063bc), so can whoever owns the Atlas cluster rotate the `devadmin` password today? If this branch was ever pushed, we may want to scrub the history too.

Small thing as well: "rookie mistake" doesn't help much in a review. The leak is serious, but pointing at the problem is enough. Happy to pair on a pre-commit secret scan (e.g. gitleaks) so this can't slip through again.
