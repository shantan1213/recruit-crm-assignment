# Recruit CRM Assignment

This project was completed as part of my Recruit CRM first-round assignment. It is a Java and Spring Boot REST API for managing candidate profiles, a reusable skill catalog, and the skills assigned to each candidate. It uses PostgreSQL for persistent storage.

## Prerequisites

- Java Development Kit (JDK) 21.
- PostgreSQL, running locally and configured to accept connections on port `5433`.
- A terminal. The included Maven Wrapper downloads and runs the required Maven version, so a separate Maven installation is not needed.

## Run the application

1. Create the database in PostgreSQL:

   ```sql
   CREATE DATABASE recruitcrm_db;
   ```

2. Configure the database login if needed. The defaults are username `postgres` and an empty password. The username and password can be overridden with the `DB_USERNAME` and `DB_PASSWORD` environment variables.

   PowerShell example:

   ```powershell
   $env:DB_USERNAME = "postgres"
   $env:DB_PASSWORD = "your-local-password"
   ```

3. From the project root, start the API:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

   The application runs with its embedded Tomcat server and listens at `http://localhost:8081`.

   To build and run the executable JAR instead:

   ```powershell
   .\mvnw.cmd package
   java -jar target\RecruitCRM-1.0.0.jar
   ```

   To run the tests, use `.\mvnw.cmd test`.

## Request flow

1. An API client sends an HTTP request to an endpoint.
2. A controller receives it; Jakarta Bean Validation checks request data.
3. The service applies application rules and coordinates the operation.
4. A mapper converts request data to or from database entities when needed.
5. A Spring Data repository uses JPA/Hibernate to read or write PostgreSQL.
6. The controller returns the response. Errors are formatted by the global exception handler.

## Architecture

The architecture overview image shows the main components. This flowchart illustrates how a typical request moves through the layers and how the response returns to the client:

```mermaid
flowchart LR
    Client["API client<br/>Swagger UI / Postman"] -->|"HTTP request"| Controller["Controller<br/>routes request"]
    Controller --> Validation["DTO + validation<br/>checks input"]
    Validation -->|"valid request"| Service["Service<br/>applies business rules"]
    Service --> Mapper["Mapper<br/>converts DTOs and entities"]
    Mapper --> Repository["Repository<br/>Spring Data JPA"]
    Repository -->|"JPA / Hibernate"| Database[("PostgreSQL")]
    Database --> Repository
    Repository --> Service
    Service --> Controller
    Controller -->|"HTTP response"| Client
    Validation -. "invalid input" .-> Errors["Global exception handler"]
    Service -. "business or lookup error" .-> Errors
    Errors -->|"HTTP error response"| Client
```

In the normal path, the controller delegates incoming data to the service after request validation. The service applies business rules and uses a mapper when it needs to convert between API DTOs and database entities. Repositories handle persistence through JPA/Hibernate; the result then travels back through the service and controller as an HTTP response. Validation and application errors are handled separately and returned to the client as error responses.

![Recruit CRM Assignment architecture overview](docs/images/system-overview.png)

## API endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| `GET`, `POST` | `/api/candidates` | List or create candidates |
| `GET`, `PUT`, `DELETE` | `/api/candidates/{id}` | Get, update, or delete a candidate |
| `GET`, `POST` | `/api/skills` | List or create skills |
| `GET`, `POST`, `DELETE` | `/api/candidates/{candidateId}/skills` | List, assign, or remove a candidate's skill assignments |

## Database

PostgreSQL stores the application's data in three main tables:

- `candidates` stores candidate profile and contact information.
- `skills` stores reusable skills.
- `candidate_skills` links candidates to skills and stores years used and proficiency.

Each candidate and skill has a generated UUID. The assignment table references both records and has a unique constraint on `(candidate_id, skill_id)`, preventing a skill from being assigned to the same candidate more than once. Hibernate is configured with `ddl-auto: update`, so it creates or updates the tables to match the entity classes when the application starts; the database itself must already exist. For production use, schema changes should be managed deliberately rather than relying on automatic updates.

![Recruit CRM Assignment database schema](docs/images/database-schema.png)

## Dependencies and why they are used

See [Dependencies and why they are used](docs/DEPENDENCIES.md) for a description of the project's dependencies and their roles.

## API documentation

![Swagger UI for the Recruit CRM Assignment API](docs/images/swagger-ui.png)

Springdoc OpenAPI generates an OpenAPI 3 specification from the application's Spring MVC endpoints and request/response models. Swagger UI reads that specification and presents the API as interactive documentation, grouped into **Skills**, **Candidates**, and **Candidate Skills**.

- Swagger UI: `http://localhost:8081/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8081/v3/api-docs`

Expand an endpoint to inspect its HTTP method, path parameters, request body, and documented responses. Choose **Try it out** to enter request data and send a request to the running application; Swagger UI displays the response status and body. This lets you explore and manually test the API in a browser without a separate API client.

OpenAPI is the machine-readable description of the API, available as JSON at `/v3/api-docs`. It describes the endpoints and the data they accept and return; Swagger UI turns that description into the interactive page shown above.

### Understanding the schemas

The **Schemas** section describes the request and response data used by the endpoints. For example, `CandidateRequest` shows which fields are required when creating or updating a candidate, while `Candidate` shows the fields returned for a saved profile. `CandidateSkillRequest` shows the skill UUID, years used, and proficiency needed to assign a skill. In Swagger UI, expand a schema to inspect its fields, data types, examples, and validation constraints before making a request.

These schemas help you prepare valid request bodies and understand the API responses. The screenshot below shows the required fields, formats such as UUID, and validation rules represented in the generated documentation:

![Swagger UI schemas for request and response models](docs/images/swagger-schemas.png)

## AI usage

- **Gemini** — used to create the architecture diagrams.
- **GitHub Copilot** — used to generate boilerplate code, assist with project documentation including this README, and help configure Log4j2 in `src/main/resources/log4j2.xml`.
- **Review** — AI-generated code and documentation were reviewed and manually modified during development.
