# DEV-02: Update README.md with running instructions and repo info

**PR Title:** DEV-02 - Add running instructions, env vars and repo info to README

## Summary

New-hires were having trouble getting the repo running, so I expanded the README with everything needed to get started.

## Changes

- Added a **Tech Stack** section (Kotlin, Spring Boot, Gradle, MongoDB)
- Added a **Prerequisites** section
- Added an **Environment Variables** section documenting `MONGO_DB_URI`, with an example value and how to set it via `.env` (plus a fallback for IDEs that don't pick up `.env`)
- Added **Running the Application** and **Running Tests** steps
- Added a **Repository Structure** section explaining the controller/service/repository/entity layers
- Added an **Endpoints** table with the currently implemented endpoints
- Added an **Implementing Features** section with tips on picking up TODO tickets

## Testing

- Followed the README steps from scratch to check they make sense
- No code changes, so no new tests

## Notes

The example connection string points to the shared dev cluster so new-hires can get going without setting up their own database.
