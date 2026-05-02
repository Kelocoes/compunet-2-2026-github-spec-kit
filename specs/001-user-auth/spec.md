# Feature Specification: User Authentication

**Feature Branch**: `001-user-auth`  
**Created**: 2026-05-01  
**Status**: Draft  
**Input**: User description: "Los usuarios deben poder iniciar sesión dentro del sistema. Para poder permitir esto, el usuario debe de estar registrado especificando su información como nombre de usuario, email, contraseña, biografía, por defecto se le deberá asignar el rol de user"

## User Scenarios & Testing *(mandatory)*

### User Story 1 - User Registration (Priority: P1)

As a new user, I want to create an account by providing my details so that I can access the system's features.

**Why this priority**: Essential for any user interaction; mandatory first step for the entire application.

**Independent Test**: Can be tested by submitting registration data and verifying that a new user record exists in the database with the 'user' role.

**Acceptance Scenarios**:

1. **Given** a new user with unique email and username, **When** they submit registration details (name, email, password, bio), **Then** an account is created and they receive a success confirmation.
2. **Given** a registration attempt with an already registered email, **When** the user submits the form, **Then** the system returns an error indicating the email is taken.

---

### User Story 2 - User Login (Priority: P1)

As a registered user, I want to log in using my credentials so that I can access my private profile and system functions.

**Why this priority**: Core functionality for returning users to access the system.

**Independent Test**: Can be tested by providing valid credentials and verifying that a session/token is returned.

**Acceptance Scenarios**:

1. **Given** a registered user, **When** they provide correct username/email and password, **Then** they are successfully authenticated.
2. **Given** a login attempt with incorrect password, **When** the user submits credentials, **Then** the system denies access with an "Invalid credentials" error.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: System MUST allow users to register with: username, email, password, and biography.
- **FR-002**: System MUST automatically assign the `user` role to every new registration by default.
- **FR-003**: System MUST validate that email and username are unique across the system.
- **FR-004**: System MUST allow users to log in using their credentials (either username or email) + password.
- **FR-005**: System MUST securely hash passwords before storage.
- **FR-006**: System MUST support dual authentication methods: Session-based for MVC templates and JWT-based for REST API endpoints.
- **FR-007**: System MUST enforce a minimum password length of 6 characters (Simple complexity).

### Key Entities

- **User**: Represents the registered individual. Attributes: id, username, email, password (hashed), biography, role (link to Role).
- **Role**: Defines a category of user access. Attributes: id, name. Has a Many-to-Many relationship with Permissions.
- **Permission**: Defines a specific action allowed in the system. Attributes: id, name.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: Users can complete the registration process in under 1 minute.
- **SC-002**: Feature documentation in `/docs` is complete and accurately describes inputs/outputs.
- **SC-003**: Service layer unit tests achieve 100% coverage.
- **SC-004**: Integration tests are validated via `.http` files and Postman collection.

## Assumptions

- Users have a valid email address.
- Dual authentication (Session + JWT) will be implemented using Spring Security.
- Token/Session expiration: 7 days for JWT, 2 hours for Sessions.
- Database is available and properly configured to store user data.

## Clarifications

### Session 2026-05-01
- Q: Authentication Mechanism → A: Must support dual authentication: Session-based (MVC) and JWT-based (REST API).
- Q: Password Security Policy → A: Simple (Min 6 chars) with mandatory secure hashing.
- Q: Primary Login Identifier → A: Both (Accept either username or email in the login field).
- Q: User Role Management → A: Single role per user, but roles have a Many-to-Many relationship with permissions.
- Q: Session and Token Expiration → A: 7 days for JWT and 2 hours for Sessions.
