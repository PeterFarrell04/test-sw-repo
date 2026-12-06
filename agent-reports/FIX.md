# DEV-02 fixes

Checked the README against the ticket ACs (running instructions plus env vars) and confirmed each claim against the repo:

- **Credentials:** no Atlas URI or `devadmin` login anywhere. Examples use `mongodb://localhost:27017/test-sw-repo`, and `.env` is git-ignored. **Still to do:** the old password is in the history of dc063bc and needs rotating.
- **Config:** the README documents `application.yaml` (`spring.mongodb.uri: ${MONGO_DB_URI}`), which matches the real file.
- **Gradle:** every command uses the wrapper (`./gradlew` / `gradlew.bat`).
- **Java:** JDK 21, which matches the toolchain in `build.gradle.kts`.
- **Endpoints/structure:** the table lists only `POST /api/users`, which is the only mapped endpoint on this branch.

**No code changes.** The PR comment's points (deleteUser 404, wildcard import, controller validation, getUser, missing tests) are about the DEV-01 code (`Turing/DEV-01`, e2a667a). That code isn't on this branch, so they should be fixed there and not in a README ticket.

No build was run because only docs changed.
