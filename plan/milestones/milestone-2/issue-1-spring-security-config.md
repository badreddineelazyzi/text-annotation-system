# Issue 1: Spring Security Configuration & UserDetailsService

## Description
To secure the NLP Annotation Platform, we need to configure Spring Security. This includes reading user credentials and roles from our MySQL database, defining URL path protections, handling custom login and logout workflows, and implementing role-based redirections upon successful authentication.

## Tasks
- [x] **CustomUserDetails & Service**: 
  - Create a custom `UserDetails` implementation (wraps our `User` entity).
  - Create a `CustomUserDetailsService` implementing Spring's `UserDetailsService` to fetch users by username from our `UserRepository`.
- [x] **SecurityFilterChain Configuration**:
  - Update `SecurityConfig.java` to define a `SecurityFilterChain` bean.
  - Set up global authorization rules:
    - Restrict `/admin/**` endpoints to `ADMIN` role.
    - Restrict `/annotator/**` endpoints to `ANNOTATOR` role.
    - Permit all access to static resources (`/css/**`, `/js/**`) and the login page.
- [x] **Form Login & Logout**:
  - Configure form login pointing to a custom `/login` page endpoint.
  - Configure an `AuthenticationSuccessHandler` to redirect Admins to their dashboard and Annotators to their task interface.
  - Configure a secure logout mechanism that invalidates the session and clears cookies.
- [x] **AuthController & Login Page**:
  - Create `AuthController.java` to serve GET `/login` and redirect `/` to login.
  - Create `login.html` Thymeleaf template with styled login form.
  - Add error, logout, and access-denied feedback messages.
- [x] **Access Denied Handling**:
  - Configure `exceptionHandling` with `accessDeniedPage` to redirect 403 errors.

## Acceptance Criteria
- [x] Users can log in using credentials verified against the `users` database table.
- [x] Unauthenticated users trying to access any internal page are redirected to the `/login` page.
- [x] Accessing `/admin/**` with an Annotator account results in a 403 Forbidden (Access Denied).
- [x] A successful login automatically routes the user to the correct landing page depending on their initialized role.
