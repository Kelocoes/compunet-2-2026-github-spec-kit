# Feature: User Authentication

This document describes the implementation and usage of the User Authentication feature, including registration and login.

## Overview

The system allows users to:

1. **Register** - Create a new account via REST API or MVC web interface.
2. **Login** - Authenticate using one of two methods:
    - **Session-based (MVC)**: For web applications using Thymeleaf templates.
    - **JWT-based (REST)**: For mobile apps or external services requiring stateless authentication.

Each new user is automatically assigned the `user` role by default with appropriate permissions.

## Registration

### Registration Logic

- **Unique Identifiers**: Both `username` and `email` must be unique across the system.
- **Security**: Passwords are hashed using BCrypt before being stored in the database.
- **Validation**: Minimum password length is 6 characters.

### REST API Registration

- **URL**: `POST /api/auth/register`
- **Body**: `UserRegistrationDto` (JSON)
- **Response**: `User` entity (JSON) with 201 Created status.

### MVC Web Registration

- **URL**: `GET /mvc/auth/register` (Displays form)
- **URL**: `POST /mvc/auth/register` (Processes form)
- **View**: `auth/register.html`
- **Redirect**: Redirects to `/mvc/auth/login?success` upon successful registration.

## Login

### Login Logic

- **Identifiers**: Users can authenticate using either `username` or `email`.
- **Credential Verification**: Password is validated against the stored BCrypt hash.
- **Response Differs by Method**:
    - **Session (MVC)**: Session cookie is created; user is redirected to the home page.
    - **JWT (REST)**: JWT token is returned with expiration time (7 days).

### Session-based Login (MVC)

- **URL**: `GET /mvc/auth/login` (Displays login form)
- **URL**: `POST /mvc/auth/login` (Processes login via Spring Security)
- **View**: `auth/login.html`
- **Success**: Redirects to `/mvc/home`
- **Failure**: Redirects back to `/mvc/auth/login?error`
- **Logout**: `GET /mvc/auth/logout` - Invalidates session and redirects to `/mvc/auth/login?logout`

### JWT-based Login (REST)

- **URL**: `POST /api/auth/login`
- **Body**: `LoginRequestDto` with `identifier` (username or email) and `password`
- **Response**: `AuthResponseDto` (JSON) with:
    - `token`: JWT token string
    - `type`: "Bearer"
    - `expiresIn`: Expiration time in seconds (604800 = 7 days)
    - `username`: Authenticated user's username
    - `role`: User's assigned role

### JWT Token Usage

Include the JWT token in subsequent REST API requests:

```
Authorization: Bearer <token>
```

## Testing

- **Unit Tests**:
    - `src/test/java/com/example/demo/service/UserServiceTest.java` (Registration)
    - `src/test/java/com/example/demo/service/AuthServiceTest.java` (Login)
- **Integration (.http)**:
    - Registration: `integration/http/register-rest.http`, `integration/http/register-mvc.http`
    - Login: `integration/http/login-rest.http`, `integration/http/login-mvc.http`
- **Postman Collection**: `integration/postman/user-auth.json`

## Security Considerations

- All passwords are hashed using BCrypt (Spring Security default).
- CSRF protection is enabled for MVC routes in production.
- JWT tokens expire after 7 days of issue.
- Sessions expire after 2 hours of inactivity (MVC).
- The `/api/**` routes are stateless (no session creation).
- The `/mvc/**` routes maintain session state.
