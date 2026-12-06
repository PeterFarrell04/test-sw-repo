# DEV-01 fixes

Addressed review feedback and the missing ACs:

- **Wildcard import:** `UserController` now imports only the annotations it uses. Also removed the stray semicolons and `()` on `@RestController` / `@PostMapping`.
- **Linear search:** `UserService.getUser` uses `userRepository.findById(id)` instead of looping over `findAll()`, and throws 404 if the user isn't found.
- **Update saved a new user:** `updateUser` now builds the user from the existing user's `id` and returns what `userRepository.save` returns. Because the `@Id` is the same, MongoDB updates the existing document in place instead of creating a new one. The entity stays immutable (rule 26).
- **Id change → 400:** `updateUser` returns 400 Bad Request if the body's id differs from the path id. It does this before any lookup or save.
- **Tests:** `UserServiceTests` covers not-found for get, update and delete, plus update with a changed id. The new `UserControllerTests` (standalone MockMvc) checks the 200, 404 and 400 status codes.

Note: no JDK is available in this environment, so the tests have not been run.