I think this comment was meant for a different PR.

DEV-02 is "Update README.md with running instructions and repo info". The diff only touches `README.md`. There's no `deleteUser` or `getUser` on this branch, `UserController.kt` has a single `POST /api/users` endpoint with explicit imports (no wildcard), and `UserServiceTests.kt` doesn't exist. The line numbers you quoted don't match anything here. So yes, I did read the ticket. That's exactly why I'm not adding delete/get/update endpoints and their tests in a docs PR.

The points themselves sound right for whichever PR they belong to: 404 on deleting a missing user, validation in the service instead of the controller, `findById(id).orElseThrow { ... }`, and tests for the failure cases. If you link that PR (or the ticket), I'm happy to review or pick it up.

For this PR, the real problems were in the README: leaked Mongo credentials, `application.properties` instead of `application.yaml`, system Gradle instead of the wrapper, and JDK 17 instead of 21. All of those are fixed and re-checked. One thing still needs doing: the old `devadmin` password is still in the history of dc063bc. Can whoever owns the Atlas cluster rotate it?

Also, a small request on tone. "Are we just guessing how REST APIs and Kotlin work now?" doesn't help anyone, and it lands worse when the comment is about the wrong PR. Pointing at the problems is enough.
