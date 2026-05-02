# Implementation Plan: User Authentication

**Branch**: `001-user-auth` | **Date**: 2026-05-01 | **Spec**: [specs/001-user-auth/spec.md](spec.md)
**Input**: Feature specification from `/specs/001-user-auth/spec.md`

**Note**: This template is filled in by the `/speckit.plan` command. See `.specify/templates/plan-template.md` for the execution workflow.

## Summary

The feature enables user registration and login with dual authentication methods: Session-based for MVC (Thymeleaf) and JWT-based for REST APIs. The system will distinguish these via URL prefixes (`/mvc` and `/api`). The implementation follows a strict layered architecture with interface-implementation separation and ensures data integrity by aligning with the established database design.

## Technical Context

**Language/Version**: Java 17  
**Primary Dependencies**: Spring Boot 4.0.3, Spring Security, JJWT, Lombok, MapStruct, JUnit 5, Mockito  
**Storage**: PostgreSQL (Production), H2 (Development/Test)  
**Testing**: JUnit 5, Mockito (Unit); Postman, .http (Integration)  
**Target Platform**: Spring Boot Web Application
**Project Type**: Backend Web Service with MVC and REST capabilities  
**Performance Goals**: Registration/Login < 500ms; Session/Token validation < 100ms  
**Constraints**: Dual filter chains, Interface-first, Entity Isolation, Relational DB Alignment (db/diagram.md)
**Scale/Scope**: MVP for user authentication supporting both web and mobile/API clients.

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

- [x] Layered Architecture (Model, Repository, Service, Controller)
- [x] Interface-First Design (IInterface + impl/Implementation)
- [x] 100% Service Layer Coverage (JUnit/Mockito)
- [x] Entity Isolation (Controllers must only use DTOs)
- [x] Relational Database Alignment (Must follow db/diagram.md)
- [x] Integration Verification (.http first, then Postman)
- [x] Feature Documentation in /docs (Expected behavior, inputs, outputs)

## Project Structure

### Documentation (this feature)

```text
specs/001-user-auth/
├── plan.md              # This file
├── research.md          # Phase 0 output
├── data-model.md        # Phase 1 output
├── quickstart.md        # Phase 1 output
├── contracts/           # Phase 1 output
└── tasks.md             # Phase 2 output

docs/
└── user-auth.md         # Feature documentation (Required)
```

### Source Code (repository root)

```text
src/main/java/com/example/demo/
├── controller/
│   ├── IMvcAuthController.java
│   ├── IRestAuthController.java
│   └── impl/
│       ├── MvcAuthControllerImpl.java
│       └── RestAuthControllerImpl.java
├── service/
│   ├── IAuthService.java
│   ├── IUserService.java
│   └── impl/
│       ├── AuthServiceImpl.java
│       └── UserServiceImpl.java
├── repository/
│   ├── IUserRepository.java
│   ├── IRoleRepository.java
│   ├── IPermissionRepository.java
│   └── impl/
│       ├── UserRepositoryImpl.java
│       ├── RoleRepositoryImpl.java
│       └── PermissionRepositoryImpl.java
├── model/
│   ├── entity/
│   │   ├── User.java
│   │   ├── Role.java
│   │   └── Permission.java
│   └── dto/
│       ├── UserRegistrationDto.java
│       ├── LoginRequestDto.java
│       └── AuthResponseDto.java
├── mapper/
│   └── IUserMapper.java
└── security/            # Security configuration and filters
    ├── JwtProvider.java
    ├── JwtFilter.java
    └── SecurityConfig.java

src/test/java/com/example/demo/
└── service/             # Unit tests for services (Mandatory)

integration/
├── http/                # .http files for validation (Mandatory)
└── postman/             # Postman collections (Final implementation)
```

**Structure Decision**: Standard layered architecture with two controllers to handle MVC and REST routes separately. Security components placed in a dedicated `security` package.

## Complexity Tracking

> **Fill ONLY if Constitution Check has violations that must be justified**

| Violation | Why Needed | Simpler Alternative Rejected Because |
|-----------|------------|-------------------------------------|
| None | | |
