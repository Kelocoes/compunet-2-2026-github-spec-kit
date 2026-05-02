<!--
Sync Impact Report
Version change: 1.0.0 → 1.1.0
List of modified principles:
- Added Principle VI: Relational Database Integrity & Design Alignment
Added sections:
- None
Removed sections:
- None
Templates requiring updates:
- .specify/templates/plan-template.md (✅ updated)
- .specify/templates/spec-template.md (✅ updated)
- .specify/templates/tasks-template.md (✅ updated)
-->
# Spring Boot Backend Standard Constitution

## Core Principles

### I. Clean Code & Separation of Responsibilities
The backend must follow a clear separation of concerns using Spring Boot's typical layered architecture: model, repository, services, and controllers. Each layer must have a distinct responsibility, and cross-layer communication must follow strict boundaries. Avoid logic in controllers; delegate to services.

### II. Interface-First Architecture
Every service, repository, and controller MUST define an interface starting with 'I' (e.g., `IUserController`). Implementations must reside in an `impl` package within their respective directory (e.g., `src/main/java/.../controller/impl/UserControllerImpl.java`). Dependency injection must be handled via Lombok's `@RequiredArgsConstructor` with `private final` fields.

### III. Rigorous Testing (NON-NEGOTIABLE)
All service layer methods must have 100% unit test coverage using JUnit 5 and Mockito in `src/test`. Integration tests must be validated using `.http` files in `integration/http` first (executable by the agent). Once validated, a corresponding Postman collection JSON must be generated/updated in `integration/postman`.

### IV. Entity Isolation & DTO Pattern
Entities must NEVER be exposed in the controller layer. All external communication must use DTOs. MapStruct mappers and Lombok (for entities, DTOs, etc.) are mandatory to minimize boilerplate and ensure type safety. Entities must stay within the service/repository layers.

### V. Modern Java Standards & Documentation
Use Java 17 features, specifically Streams and functional programming patterns where appropriate. For every feature implemented, detailed documentation must be created in `/docs` explaining its purpose, expected behavior, inputs, and outputs.

### VI. Relational Database Integrity & Design Alignment
The database schema and its corresponding entities MUST strictly adhere to the design specified in `db/diagram.md`. Any proposed changes to the data model during feature implementation must be reflected in the diagram first. Entity relationships (One-to-Many, Many-to-Many) must follow the established relational patterns in the diagram to ensure cross-feature consistency.

## Technical Stack & Conventions

The application must be developed using the following stack:
- **Language**: Java 17
- **Framework**: Spring Boot
- **Boilerplate**: Lombok (@RequiredArgsConstructor, @Data, @Builder, etc.)
- **Mapping**: MapStruct
- **Testing**: JUnit 5, Mockito, Postman
- **Dependency Management**: Maven (pom.xml)

## Integration Testing Workflow

Integration tests follow a strict two-step verification process to ensure endpoint correctness:
1. **Validation**: Create `.http` files in `integration/http`. These files must be executable to verify the endpoint behavior during development.
2. **Implementation**: After successful validation, generate or update the Postman collection JSON in `integration/postman`. This serves as the final integration test suite.

## Governance

- All Pull Requests and implementation plans must be verified against this constitution.
- Complexity must be justified if it deviates from the standard layered architecture.
- No direct field injection is allowed; always use constructor injection via Lombok.
- Interface/Implementation separation is mandatory for all core layers (Controller, Service, Repository).
- Documentation in `/docs` is a hard requirement for feature completion.

**Version**: 1.1.0 | **Ratified**: 2026-05-01 | **Last Amended**: 2026-05-01
