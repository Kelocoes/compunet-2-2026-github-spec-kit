# Data Model: User Authentication

This document describes the entities and relationships for the User Authentication feature, strictly following `db/diagram.md`.

## Entities

### User
Represents a registered individual.
- `id`: `Integer` (Primary Key)
- `username`: `String` (Unique, Mandatory)
- `email`: `String` (Unique, Mandatory)
- `passwordHash`: `String` (Mandatory, BCrypt)
- `bio`: `String` (Optional)
- `createdAt`: `LocalDateTime` (Auto-generated)
- `role`: `Role` (Many-to-One, Mandatory)

### Role
Defines a category of user access.
- `id`: `Integer` (Primary Key)
- `name`: `String` (Unique, Mandatory, e.g., 'user', 'admin')
- `description`: `String` (Optional)
- `permissions`: `Set<Permission>` (Many-to-Many)

### Permission
Defines a specific action allowed in the system.
- `id`: `Integer` (Primary Key)
- `name`: `String` (Unique, Mandatory, e.g., 'READ_PROFILE', 'WRITE_COMMENT')
- `description`: `String` (Optional)

## Relationships
- **User (M) ↔ Role (1)**: Each user has exactly one role.
- **Role (M) ↔ Permission (N)**: Roles have multiple permissions, and permissions can belong to multiple roles. Handled via join table `role_permissions`.

## Validations
- **Email**: Must be a valid format and unique.
- **Username**: Must be unique, min 3 chars.
- **Password**: Min 6 characters (as per FR-007).
