# DEV-01: Add get, update and delete endpoints for users

**Ticket:** DEV-01 - Implement Read, Update and Delete methods for users

## Summary
Before this change, users could only be created. This PR adds get by id, update name and delete.

## Changes
- **UserService**
  - `getUser(id)` looks the user up with `findById` and throws `ResponseStatusException(NOT_FOUND)` if it isn't there.
  - `updateUser(id, newUser)` gets the existing user (so it returns 404 if not found), copies over only the `name`, then saves it.
  - `deleteUser(id)` deletes the user through the repository.
  - Removed the `//TODO: DEV-XX` placeholders.
- **UserController**
  - `GET /api/users/{id}`
  - `PUT /api/users/{id}`: returns 400 Bad Request if the id in the body doesn't match the path id, so the unique identifier can't be changed.
  - `DELETE /api/users/{id}`
- **Tests**
  - Added `UserServiceTests` (Mockito, mocked repository) covering create, get (found / not found), update (success / not found) and delete.

## Notes
- No repository changes were needed. `MongoRepository` already provides `findById` and `deleteById`.
- I couldn't run the Gradle build locally because I don't have a JDK set up on this machine. Could someone run `./gradlew test` before merging?
