# DEV-01: Implement Read, Update and Delete methods for users

**PR title:** DEV-01 - Add get, update and delete endpoints for users

## Summary
Adds the missing read, update and delete operations for users, so the user resource now has full CRUD.

## Changes
- **UserService**
  - `getUser(id)` looks the user up with `findById` and throws a `ResponseStatusException` (404) if it isn't found.
  - `updateUser(id, newUser)` returns 400 Bad Request if the body's id differs from the path id, 404 if the user doesn't exist, and otherwise updates the name.
  - `deleteUser(id)` checks that the user exists (404 if not) and then deletes it.
- **UserController**
  - `GET /api/users/{id}`
  - `PUT /api/users/{id}`
  - `DELETE /api/users/{id}`
- **Tests**
  - `UserServiceTests`: create, get, update and delete, plus the not-found cases for each and update with a changed id.
  - `UserControllerTests`: standalone MockMvc tests that check the HTTP status codes (200, 404, 400).
  - Fixed coding standards in `UserController`: no wildcard imports, no semicolons, no `()` on annotations. Files use CRLF with no trailing newline.

## Notes
- No changes to `UserRepository` were needed; the built-in `MongoRepository` methods are enough.
- I couldn't run `./gradlew test` locally because my environment has no JDK set up. Please let CI run it.
