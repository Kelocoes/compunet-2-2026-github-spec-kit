# MVC Route Mapping: User Authentication

**Base URL**: `/mvc`

## Routes

### 1. Registration Page
- **URL**: `GET /auth/register`
- **View**: `auth/register.html` (Thymeleaf)
- **Description**: Renders the registration form.

### 2. Registration Action
- **URL**: `POST /auth/register`
- **Description**: Processes registration. Redirects to login on success.

### 3. Login Page
- **URL**: `GET /auth/login`
- **View**: `auth/login.html` (Thymeleaf)
- **Description**: Renders the login form.

### 4. Login Action
- **URL**: `POST /auth/login`
- **Description**: Spring Security handles this via `formLogin()`. Redirects to `/mvc/home` on success.

### 5. Logout
- **URL**: `GET /auth/logout`
- **Description**: Invalidates the session and redirects to login.
