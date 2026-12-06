# DEV-01 intentional mistakes

1. **Missing AC: delete has no 404**: `src/main/kotlin/sw_example/test_sw_repo/services/UserService.kt` lines 20-22. `deleteUser` calls `deleteById` without checking that the user exists, so deleting an unknown id returns 200 instead of 404.
2. **Business logic in controller / standards violations**: `src/main/kotlin/sw_example/test_sw_repo/controllers/UserController.kt` line 4 uses a wildcard import (`org.springframework.web.bind.annotation.*`), which breaks rule 37. Lines 36-38 put the id-mismatch validation in the controller with an early return, which breaks rules 15 and 18 (controllers stay thin, logic goes in services).
3. **Overly verbose implementation**: `UserService.kt` lines 24-37. `getUser` uses a mutable nullable var, a redundant else branch and a second if/else where `findById(id).orElseThrow { ... }` would do.
4. **Missing test edge cases**: `src/test/kotlin/sw_example/test_sw_repo/services/UserServiceTests.kt`. There is no test for the bad request returned when the id is changed on update (the ticket specifically asks for this), and no delete-not-found test. `deleteUserCallsRepository` (lines 58-63) only checks the happy path.
