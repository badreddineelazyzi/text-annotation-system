# Issue 5: Application Architecture & Package Structure

## Description
To maintain a scalable and easily navigable codebase, the application needs a well-defined package structure based on architectural best practices (Controller-Service-Repository pattern). We must also set up the structural foundation for the Thymeleaf frontend, including shared layouts.

*(Note: We already created the `domain` (model), `repository`, and `config` packages in previous issues).*

## Packages Structure
- `controller` — Spring MVC Controllers (Handles HTTP requests and returns Views/JSON).
- `service` — Business logic (interfaces and their implementations).
- `repository` — Data access (Spring Data JPA interfaces) - *Done*.
- `domain.entity` — JPA Entities (Database models) - *Done*.
- `domain.enums` — Shared enumerations - *Done*.
- `domain.dto` — Data Transfer Objects (Used to pass data between frontend and backend securely).
- `config` — Spring Beans and Configurations - *Done*.
- `bootstrap` — CommandLineRunners and initializers - *Done*.

## Frontend Resources
- `src/main/resources/templates/` — Thymeleaf HTML pages.
- `src/main/resources/templates/layout/` — Shared Thymeleaf layouts (Headers, Footers, Navbars).
- `src/main/resources/static/css/` — Custom CSS files.
- `src/main/resources/static/js/` — Custom JavaScript files.

## Tasks
- [ ] **Create Packages**: Ensure all standard Java packages exist inside `com.nlp.annotation`.
- [ ] **Create Resource Folders**: Create the `static/css`, `static/js`, and `templates/layout` directories.
- [ ] **Thymeleaf Layouts**: Create a base layout (`base.html`) in the `templates/layout` folder using Thymeleaf layout fragments.
- [ ] **UI Assets**: Add a basic global stylesheet (`style.css`) linked in the layout, establishing standard fonts or margins.

## Acceptance Criteria
- [ ] The Java source tree is fully organized according to the MVC pattern.
- [ ] The static and templates directories are initialized.
- [ ] A reusable `base.html` template exists, demonstrating `th:fragment` usage so future pages (Login, Dashboard) can inherit the common `head`, `navbar`, and `footer` elements.
