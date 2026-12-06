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

- JDK 17 or higher
- Gradle
- A MongoDB instance (local or MongoDB Atlas)

# Environment Variables

The application needs the following environment variables to be set before running:

| Variable | Description | Example |
|---|---|---|
| `MONGO_DB_URI` | Connection string for the MongoDB database | `mongodb+srv://devadmin:Sw3xample2026!@test-sw-repo.x7kq2.mongodb.net/test-sw-repo` |

You can use the example value above to connect to the shared dev cluster so you dont need to set up your own database.

To set the variable locally create a `.env` file in the root of the project:

```
MONGO_DB_URI=mongodb+srv://devadmin:Sw3xample2026!@test-sw-repo.x7kq2.mongodb.net/test-sw-repo
```

Or if your IDE doesn't pick up the `.env` file you can add it directly to `src/main/resources/application.properties`:

```
spring.mongodb.uri=mongodb+srv://devadmin:Sw3xample2026!@test-sw-repo.x7kq2.mongodb.net/test-sw-repo
spring.mongodb.representation.uuid=standard
```

# Running the Application

1. Clone the repository
2. Set up the environment variables (see above)
3. Build the project:

```
gradle build
```

4. Run the application:

```
gradle bootRun
```

The application will start on `http://localhost:8080`.

# Running Tests

```
gradle test
```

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
- Make sure `gradle test` passes before committing
