# Employee Spring Boot REST API

This is a simple Spring Boot RESTful API to manage employees. It supports CRUD operations with validation and global exception handling.

## Technical stack
- Spring Boot (Web, Data JPA)
- H2 in-memory database
- Validation (JSR-380)
- Maven

## Run
Requirements: Java 8+ and Maven installed.

1. Import the project folder into VS Code (or open terminal inside the project).
2. Build & run with Maven:
   ```bash
   mvn spring-boot:run
   ```
3. The API will be available at `http://localhost:8080/api/employees`.
4. H2 console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:employeedb`, user: `sa`, no password)

## Endpoints
- GET /api/employees
- GET /api/employees/{id}
- POST /api/employees
- PUT /api/employees/{id}
- DELETE /api/employees/{id}

Validation errors and not-found errors return JSON error responses with appropriate HTTP status codes.
