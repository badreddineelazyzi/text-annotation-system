# Issue 1: Set Up Docker Compose Environment for MySQL Database

## Description
To ensure a consistent, isolated, and reproducible local development environment across the team, we need to set up Docker Compose. This initial setup will orchestrate a MySQL database required for the Spring Boot backend. 

Using Docker Compose eliminates "it works on my machine" issues and streamlines the onboarding process. Future services (e.g., Spring Boot application, python-based NLP microservices) can easily be appended to this configuration as the architecture scales.

## Objectives
- Containerize the local database environment using MySQL (or MariaDB).
- Establish data persistence so development data is not lost upon container restarts.
- Provide a database administration UI (like phpMyAdmin) for easy data inspection and manipulation.

## Tasks
- [ ] **Create `docker-compose.yml`**: Add the compose file to the root directory of the project.
- [ ] **Define MySQL Service**: 
  - Use official image: `mysql:8.0` (or `mariadb:latest`).
  - Expose and map standard port `3306` to `3306` on the host.
- [ ] **Configure Environment Variables**:
  - Set `MYSQL_ROOT_PASSWORD`.
  - Set `MYSQL_DATABASE` (e.g., `nlp_annotation_db`).
  - Set `MYSQL_USER` and `MYSQL_PASSWORD` for the application's runtime usage.
- [ ] **Set Up Volumes**: Configure a named volume mapping to `/var/lib/mysql` to ensure durable database persistence.
- [ ] **Add Database GUI**: Add a `phpmyadmin` service linked to the MySQL container on an accessible host port (e.g., `8080`).
- [ ] **Documentation**: Update `README.md` with a "Local Environment Setup" section specifying how to spin up/down the infrastructure (`docker-compose up -d`).

## Acceptance Criteria
- [ ] Running `docker-compose up -d` successfully spins up both the MySQL and GUI containers without errors.
- [ ] The database is accessible externally via `localhost:3306` using standard database tools (DBeaver, DataGrip, IntelliJ Database tool).
- [ ] The GUI (phpMyAdmin) is accessible via the browser at `http://localhost:8080`.
- [ ] Data is persistent: running `docker-compose down` followed by `docker-compose up -d` retains newly created schemas and tables.
- [ ] The Spring Boot default connection settings successfully authenticate using the provided DB credentials.

## Technical Notes & Best Practices
- Consider using a `.env` file to manage the environment variables for your containers securely. Add `.env` to `.gitignore` and supply a `.env.example` in the repository.
- Ensure proper configuration of character encoding (`utf8mb4`) natively in MySQL configurations to support NLP datasets which might have varied text encodings.
