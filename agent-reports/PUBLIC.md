# DEV-01: Implement Read, Update and Delete methods for users

**PR title:** DEV-01 - Add get, update and delete endpoints for users

## Summary
Adds the missing read, update and delete operations for users, so the user resource now has full CRUD.

## Changes
- **UserService**
  - `getUser(id)` returns the user, or throws a `ResponseStatusException` (404) if it isn't found.
  - `updateUser(id, newUser)` updates only the user's name. The existing id is kept, so the unique identifier can't be changed.
  - `deleteUser(id)` checks that the user exists (404 if not) and then deletes it.
- **UserController**
  - `GET /api/users/{id}`
  - `PUT /api/users/{id}`
  - `DELETE /api/users/{id}`
- **Tests**
  - Added `UserServiceTests` with Mockito-based unit tests for create, get (found and not found), update and delete.

## Notes
- No changes to `UserRepository` were needed; the built-in `MongoRepository` methods are enough.
- I couldn't run `./gradlew test` locally because my environment has no JDK set up. Please let CI run it.
