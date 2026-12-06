# DEV-01 fixes

- **Delete 404**: `UserService.deleteUser` now checks `existsById` and throws `ResponseStatusException(NOT_FOUND)` before deleting.
- **Controller**: replaced wildcard import with explicit imports; removed id-mismatch check/early return. Controller now only delegates.
- **Validation moved to service**: `UserService.updateUser` throws `BAD_REQUEST` when the body id differs from the path id (checked before the lookup, nothing saved).
- **getUser**: simplified to `findById(id).orElseThrow { ResponseStatusException(NOT_FOUND, ...) }`.
- **Tests**: added update-id-mismatch (400, no save), delete-found and delete-not-found (404, no delete) tests; get-not-found now asserts the status code.

Not run locally — tests were written but the build wasn't executed in this session.
