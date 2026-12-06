I think this comment belongs on the DEV-01 PR, not this one.

DEV-02 is "Update README.md with running instructions and repo info", and the diff only touches `README.md`. There's no `deleteUser` or `getUser` on this branch, `UserController.kt` has a single `POST /api/users` with explicit imports, and `UserServiceTests.kt` doesn't exist. None of the line numbers you quoted match anything here. So yes, I read the ticket, and that's why I'm not adding endpoints and tests to a docs PR.

The points themselves are fair for DEV-01: 404 on deleting a missing user, the id-mismatch check moved into the service, `findById(id).orElseThrow { ... }`, and tests for the failure cases. Please raise them on that PR so they get tracked there.

For this PR, the README is re-checked against the repo (JDK 21, Gradle wrapper, `application.yaml`, `MONGO_DB_URI`, no credentials). One thing is still open: the old `devadmin` password is in the history of dc063bc. Can whoever owns the Atlas cluster rotate it?

On tone: "are we just guessing how REST APIs and Kotlin work now?" doesn't help anyone, and it lands worse when it's on the wrong PR. Pointing at the problems is enough.
