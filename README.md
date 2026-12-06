# General Info

This repository is a small example project which can be used to simulate software engineering development.

Many areas of this repository are left as TODO for possible development tickets.

The initial repository was not created using any AI Models, but used the Spring Framework.

Branches and Forks of this repository are intended to be worked on by AI Agents <b>Only</b>

# Tech Stack

- Kotlin 2.3.21
- Spring Boot 4.1.1 (Spring Web MVC + Spring Data MongoDB)
- Gradle (Kotlin DSL)
- MongoDB

# Prerequisites

Before running the project make sure you have the following installed:

- JDK 21 (the Gradle toolchain in `build.gradle.kts` targets Java 21)
- A MongoDB instance (e.g. a local `mongod` or your own Atlas cluster)

You do **not** need Gradle installed - always use the Gradle wrapper (`./gradlew` / `gradlew.bat`) included in the repo so everyone builds with the same Gradle version.

# Environment Variables

The application needs the following environment variables to be set before running:

| Variable | Description | Example |
|---|---|---|
| `MONGO_DB_URI` | Connection string for the MongoDB database | `mongodb://localhost:27017/test-sw-repo` |

`MONGO_DB_URI` is read by `src/main/resources/application.yaml`:

```yaml
spring:
    mongodb:
        uri: ${MONGO_DB_URI}
```

Do not hardcode a connection string in `application.yaml` or any other tracked file, and never commit real credentials. Set the variable in your shell or your IDE run configuration instead:

macOS / Linux:

```
export MONGO_DB_URI=mongodb://localhost:27017/test-sw-repo
```

Windows (PowerShell):

```
$env:MONGO_DB_URI="mongodb://localhost:27017/test-sw-repo"
```

If you keep the value in a local `.env` file for your IDE, note that `.env` is git-ignored and must stay that way. Spring Boot does not load `.env` files on its own, so your IDE/plugin must export it as an environment variable.

# Running the Application

1. Clone the repository
2. Set up the environment variables (see above)
3. Build the project:

```
./gradlew build        # macOS / Linux
gradlew.bat build      # Windows
```

4. Run the application:

```
./gradlew bootRun      # macOS / Linux
gradlew.bat bootRun    # Windows
```

The application will start on `http://localhost:8080`.

# Running Tests

```
./gradlew test         # macOS / Linux
gradlew.bat test       # Windows
```

Note: the context-load test needs `MONGO_DB_URI` to be set as well.

# Repository Structure

The code is located in `src/main/kotlin/sw_example/test_sw_repo/` and is split into layers:

| Folder | Description |
|---|---|
| `controllers/` | REST controllers, all endpoints are under `/api/` |
| `services/` | Business logic |
| `repositories/` | MongoDB repositories (extend `MongoRepository`) |
| `entities/` | MongoDB documents |

Requests flow Controller -> Service -> Repository -> Entity.

# Endpoints

| Method | Path | Description |
|---|---|---|
| POST | `/api/users` | Create a user |

# Implementing Features

- Look for `//TODO: DEV-XX` comments in the code, these are placeholders for tickets
- When adding a new entity create the Entity, Repository, Service and Controller for it
- Remove the TODO comment once the ticket is implemented
- Make sure `./gradlew test` (or `gradlew.bat test`) passes before committing
