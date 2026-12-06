# DEV-01 intentional mistakes

1. **Missing AC: no 400 when the id is changed.** `src/main/kotlin/sw_example/test_sw_repo/services/UserService.kt` lines 43-48 (`updateUser`). The id in the request body is silently ignored instead of returning 400 Bad Request when it differs from the path id.
2. **Poor, verbose implementation.** `UserService.kt` lines 27-40 (`getUser`). It loads every user with `findAll()` and loops through them, comparing ids as strings, instead of calling `findById(id)`. This is O(n) and loads the whole collection on every get, update and delete.
3. **Coding standards broken.** `src/main/kotlin/sw_example/test_sw_repo/controllers/UserController.kt` line 4 uses a wildcard import (`org.springframework.web.bind.annotation.*`, against rule 37). Lines 28, 37 and 45 end with semicolons (rule 35). The new service file also has a trailing newline (rule 38).
4. **Missing test edge cases.** `src/test/kotlin/sw_example/test_sw_repo/services/UserServiceTests.kt` has no tests for update when the user isn't found, delete when the user isn't found, or update with a different id. There are also no controller-level tests checking the HTTP status codes.

Note: the tests were not run because no JDK is available in this environment.
