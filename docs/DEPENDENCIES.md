# Dependencies and why we use them

These are the libraries this Recruit CRM API relies on. Each one supports a part of the app: exposing candidate and skill endpoints, saving profiles to PostgreSQL, checking incoming data, or making the API easier to explore and test. The dependencies are declared in `pom.xml`.

## Application dependencies

### Spring Boot Web MVC (`spring-boot-starter-webmvc`)

- This is what lets the app expose its candidate and skill features as HTTP endpoints.
- `CandidateController`, `SkillController`, and `CandidateSkillController` use it to handle requests under `/api/candidates` and `/api/skills`.
- It maps methods such as `GET`, `POST`, `PUT`, and `DELETE` to the controller methods that perform those operations.
- It also handles JSON request and response bodies, so clients can send candidate details and receive the created or updated records.
- It brings in embedded Tomcat, allowing us to package the app as a JAR and run it without installing a separate web server.

### Spring Data JPA and Hibernate (`spring-boot-starter-data-jpa`)

- The API needs to keep candidate profiles, reusable skills, and candidate-skill assignments in PostgreSQL; this dependency provides the persistence layer for that data.
- The repository classes use Spring Data JPA to look up, create, update, and delete records.
- Hibernate maps the `Candidate`, `Skill`, and `CandidateSkill` Java entities to their database tables.
- It handles the database work behind operations such as listing candidates or retrieving the skills assigned to one candidate.
- Using repositories and entity mappings means the services don't have to hand-write SQL for every routine database operation.

### Spring Boot Validation (`spring-boot-starter-validation`)

- Candidate, skill, and skill-assignment requests are checked before the service processes them.
- The request DTOs declare the rules: for example, candidate names and email cannot be blank, and email must have a valid format.
- A candidate's years of experience and the years used for a skill must be zero or greater.
- `@Valid` on the controller request bodies triggers these checks when a client submits a `POST` or `PUT` request.
- Invalid input is handled by the API's error-handling flow instead of being saved as a record.

### Log4j2 (`spring-boot-starter-log4j2`)

- We use Log4j2 for application logs instead of Spring Boot's default Logback.
- It records useful startup information and diagnostics when API requests or application components encounter problems.
- The configuration in `src/main/resources/log4j2.xml` writes logs to `C:\apps\logs\RecruitCRM\RecruitCRM.log`.
- It also rolls log files when they reach the configured size or time threshold, helping keep the active log manageable.
- Older rolled logs are compressed and kept in the same application-specific folder.

### PostgreSQL JDBC driver (`postgresql`)

- This is the driver that lets the Java application connect to the PostgreSQL database.
- Spring Data JPA and Hibernate rely on it to send database operations to PostgreSQL and read the results.
- The application uses it for the `candidates`, `skills`, and `candidate_skills` data.
- The connection URL is set in `application.yaml`; the username and password can be supplied with `DB_USERNAME` and `DB_PASSWORD`.
- It is a runtime dependency: the application needs it when running, but it does not provide application code that we compile against directly.

### Lombok (`lombok`)

- Lombok helps keep the entity and other Java classes from filling up with repetitive getters, setters, and constructors.
- It generates those methods during compilation from annotations in the source code.
- The Maven compiler configuration registers Lombok as an annotation processor so those generated methods are available to the compiler.
- That leaves the classes easier to scan for the fields and behavior that matter to the CRM.
- Lombok is not needed after compilation, so it is optional and excluded from the packaged JAR.

### Springdoc OpenAPI and Swagger UI (`springdoc-openapi-starter-webmvc-ui`)

- The project uses this dependency to publish documentation for the candidate, skill, and candidate-skill endpoints.
- It reads the Spring MVC controllers and their API annotations to generate the OpenAPI description.
- Request DTOs also include schema details and examples, which appear in the documentation alongside field types and validation requirements.
- The generated JSON is available at `/v3/api-docs`, and the interactive Swagger UI is available at `/swagger-ui.html`.
- Swagger UI gives us a convenient way to inspect endpoints and try requests in a browser while developing the API.

## Test dependencies

### Spring Boot Web MVC Test (`spring-boot-starter-webmvc-test`)

- This starter supplies the Spring Boot and MVC testing tools used by the project's web tests.
- It helps tests exercise how the application handles HTTP requests and responses.
- It is useful for checking the controller-facing behavior of the REST API.
- Maven includes it only for the test phase; it is not part of the running application's dependencies.
- Its default logging starter is excluded so the test setup uses the same Log4j2 implementation as the application.

### Spring Boot Data JPA Test (`spring-boot-starter-data-jpa-test`)

- This starter provides test support for the part of the application that stores and retrieves data.
- It helps exercise JPA and repository behavior used for candidate and skill records.
- It complements the MVC test starter by covering persistence concerns rather than HTTP handling.
- Maven includes it only when compiling or running tests.
- Keeping these test tools in test scope prevents them from being packaged into the executable application JAR.

The Spring Boot parent in `pom.xml` manages versions for Spring Boot dependencies so they work together. Springdoc OpenAPI has its version specified directly in `pom.xml`.
