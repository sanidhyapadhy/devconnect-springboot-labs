# DevConnect Lab 01

Group C Spring Boot API for developer and project modules.

## Setup

1. Install Java 17 and PostgreSQL.
2. Create a PostgreSQL database named `devconnectc`.
3. Create a database user with access to that database.
4. Set `spring.datasource.url`, `spring.datasource.username`, and `spring.datasource.password` in `src/main/resources/application.properties`.
5. Run `.\mvnw.cmd spring-boot:run`.

Do not commit database credentials. Test runs use an isolated H2 database.

## Endpoints

### Developers

| Method | Path | Description |
|---|---|---|
| POST | `/api/v1/developers` | Create developer |
| GET | `/api/v1/developers` | List developers |
| GET | `/api/v1/developers/{id}` | Retrieve developer |
| GET | `/api/v1/developers/search?skill=Java` | Search by skill |
| PUT | `/api/v1/developers/{id}` | Replace developer fields |
| PATCH | `/api/v1/developers/{id}` | Partially update developer |

Developer create/update fields: `name`, `email`, `phoneNumber`, `bio`, `city`, `skills`, `linkedInUrl`, `githubUrl`, `yearsOfExperience`. IDs and timestamps are server-controlled.

### Projects

| Method | Path | Description |
|---|---|---|
| POST | `/api/v1/projects` | Create project |
| GET | `/api/v1/projects` | List projects |
| GET | `/api/v1/projects/{projectId}` | Retrieve project |
| GET | `/api/v1/projects/search?skill=Spring` | Search by skill |
| GET | `/api/v1/projects/developer/{developerId}` | Retrieve projects owned or joined by developer |
| PUT | `/api/v1/projects/{projectId}` | Replace project fields |
| PATCH | `/api/v1/projects/{projectId}` | Partially update project |

Project create/update fields: `projectTitle`, `projectDescription`, `skills`, `projectOwnerId`, `gitHubUrl`, `memberIds`. IDs and timestamps are server-controlled.

## PATCH behavior

Only fields present in a PATCH request are changed. Explicit `null` for an optional string, collection, or numeric field clears that field or replaces a collection with an empty list. Explicit `null` for `name`, `email`, `phoneNumber`, or `bio` leaves the existing required developer field unchanged. Project descriptions and URLs are nullable fields and explicit `null` clears them.

## Verification checks

- H2 Spring context test
- Create and retrieve developer/project
- Full and partial update
- Matching and nonmatching skill searches
- Project lookup by owner/member developer ID
- Unknown ID and duplicate developer/project conflicts
