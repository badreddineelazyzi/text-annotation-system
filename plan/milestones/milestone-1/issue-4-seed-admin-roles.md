# Issue 4: Database Seeder for Default Admin

## Description
To ensure the application is usable immediately after deployment or local setup, we need a mechanism to initialize default data in the database. Specifically, the system requires a root Administrator account to be present so that the application owner can log in and begin creating Annotator accounts or uploading datasets.

As per the requirements, the system has a single default Admin account. Since we used the `Role` enum in Issue 3, we don't need to seed a separate roles table; we simply need to seed a `User` entity with `Role.ADMIN`.

## Tasks
- [ ] **Define Password Encoder**: Create a configuration bean for `BCryptPasswordEncoder` to securely hash the admin's password before storing it natively.
- [ ] **Create Data Seeder**: Implement a `CommandLineRunner` component that runs automatically precisely when the Spring Boot application starts.
- [ ] **Admin Verification Logic**: Check if an admin account already exists in the database (e.g., searching by `admin` username or `Role.ADMIN`).
- [ ] **Seed Admin**: If no admin is found, create the default admin user with predefined credentials (e.g., `admin` / `admin_password`), encrypting the password.

## Acceptance Criteria
- [ ] Starting the application automatically provisions an Admin user in the `users` table.
- [ ] The password stored in the database is fully hashed (BCrypt) and not plaintext.
- [ ] Restarting the application does NOT duplicate the admin account or crash due to Unique Constraint violations.
- [ ] The console logs clearly indicate whether the admin account was created or already existed.
