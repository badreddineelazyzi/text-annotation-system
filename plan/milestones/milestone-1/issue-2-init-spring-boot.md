# Issue 2: Initialize Spring Boot Backend (Maven)

## Description
Set up the core Spring Boot application using Maven. This establishes the foundation for the NLP Annotation Platform backend. The project must be configured with all essential dependencies required for web routing, database persistence, security, templating, and developer productivity.

## Objectives
- Scaffold a new Spring Boot Maven project.
- Integrate required dependencies for the first iteration.
- Configure application properties to connect to the MySQL database set up in Issue 1.
- Ensure the application builds successfully and connects to the database upon startup.

## Required Dependencies
- **Spring Web:** For building RESTful endpoints and MVC controllers.
- **Spring Data JPA:** For ORM and database interaction.
- **Spring Security:** For authentication and role-based access control.
- **Thymeleaf:** For server-side rendering of frontend pages.
- **MySQL Driver:** For communicating with the MySQL database.
- **Lombok:** To reduce boilerplate code (Getters, Setters, Constructors).
- **Spring Boot DevTools:** For fast application restarts and live reloading.

## Tasks
- [ ] **Generate Project:** Scaffold the Spring Boot project using Maven (e.g., via Spring Initializr).
- [ ] **Configure `pom.xml`:** Validate all mentioned dependencies are present and properly versioned.
- [ ] **Application Configuration:** Set up `src/main/resources/application.properties` (or `application.yml`) to configure the datasource using environment variables pointing to our Docker Compose MySQL instance.
- [ ] **Verify Boot:** Run the application locally and verify that it starts without fatal errors and connects successfully to the database.

## Acceptance Criteria
- [ ] The project follows standard Maven structure (`src/main/java`, `src/main/resources`, etc.).
- [ ] `pom.xml` contains all required dependencies.
- [ ] The `application.properties` pulls DB credentials dynamically (e.g. `spring.datasource.username=${MYSQL_USER}`) or uses safe development defaults matching the local setup.
- [ ] Running `./mvnw spring-boot:run` (or `mvn ...`) boots the server successfully on port `8080`.
- [ ] No database connection errors appear in the startup logs.
