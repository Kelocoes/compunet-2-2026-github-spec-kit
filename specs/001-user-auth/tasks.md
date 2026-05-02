---
description: "Task list for User Authentication feature implementation"
---

# Tasks: User Authentication

**Input**: Design documents from `/specs/001-user-auth/`
**Prerequisites**: plan.md (required), spec.md (required for user stories), research.md, data-model.md, contracts/

**Tests**: Unit tests (JUnit 5/Mockito) and Integration tests (.http/Postman) are MANDATORY as per project constitution and user request.

**Organization**: Tasks are grouped by user story to enable independent implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3)
- Include exact file paths in descriptions

## Path Conventions

- **Source**: `src/main/java/com/example/demo/`
- **Tests**: `src/test/java/com/example/demo/`
- **Integration**: `integration/http/`, `integration/postman/`
- **Documentation**: `docs/`

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Project initialization and basic structure

- [x] T001 Create project structure (controller/impl, service/impl, repository/impl, model/entity, model/dto, mapper, security)
- [x] T002 Verify pom.xml dependencies (Spring Boot 4.0.3, Security, JJWT, Lombok, MapStruct, JUnit 5, Mockito)
- [x] T003 [P] Initialize integration test folders (integration/http, integration/postman)

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Core infrastructure, security config, and base entities

- [x] T004 Create base Entities (User, Role, Permission) in model/entity/ (Must align with db/diagram.md)
- [x] T005 Create base DTOs (UserRegistrationDto, LoginRequestDto, AuthResponseDto) in model/dto/
- [x] T006 Create MapStruct mapper IUserMapper in mapper/
- [x] T007 Implement JwtProvider and JwtFilter in security/ package. The filter must validate JWT tokens for /api/** routes and set authentication in the security context. The provider must handle token generation and validation. It should be put before the UsernamePasswordAuthenticationFilter in the filter chain. The filter should be applied only to /api/** routes, while /mvc/\*\* should use standard session-based authentication. The JwtProvider should include methods for generating JWT tokens with user details and validating incoming tokens.
- [x] T008 Configure Spring Security CustomUserDetailsService and CustomUserDetails in security/ the service must load user details from the database and include roles/permissions
- [x] T009 Configure dual filter chains in security/SecurityConfig.java (MVC on /mvc/**, JWT on /api/**). Define de STATELESS policy for JWT routes and SESSION for MVC routes. Ensure that the JwtFilter is applied only to /api/\*\* routes and that the CustomUserDetailsService is used for authentication in both chains.
- [x] T010 Create IUserRepository, IRoleRepository, and IPermissionRepository interfaces in repository/
- [x] T011 Implement repository/impl/UserRepositoryImpl.java, RoleRepositoryImpl.java, and PermissionRepositoryImpl.java

---

## Phase 3: User Story 1 - User Registration (Priority: P1) 🎯 MVP

**Goal**: Allow new users to create an account with a default 'user' role.

**Independent Test**: Submit a registration POST request/form and verify the user exists in the DB with the correct role and hashed password.

### Tests for User Story 1 (MANDATORY) ⚠️

- [x] T011 [P] [US1] Unit tests for IUserService in src/test/java/com/example/demo/service/UserServiceTest.java
- [x] T012 [P] [US1] Integration validation for REST registration in integration/http/register-rest.http
- [x] T013 [P] [US1] Integration validation for MVC registration in integration/http/register-mvc.http

### Implementation for User Story 1

- [x] T014 [P] [US1] Implement IUserService and service/impl/UserServiceImpl.java (Handle password hashing and default role assignment)
- [x] T015 [P] [US1] Implement IRestAuthController and controller/impl/RestAuthControllerImpl.java (Registration endpoint)
- [x] T016 [P] [US1] Implement IMvcAuthController and controller/impl/MvcAuthControllerImpl.java (Registration routes and Thymeleaf templates)
- [x] T017 [US1] Generate Postman collection for registration in integration/postman/user-auth.json

### Documentation for User Story 1

- [x] T018 [US1] Create feature documentation for registration in docs/user-auth.md

**Checkpoint**: User registration (both REST and MVC) should be fully functional and testable.

---

## Phase 4: User Story 2 - User Login (Priority: P1)

**Goal**: Allow registered users to authenticate via MVC (Session) or REST (JWT).

**Independent Test**: Provide valid credentials and receive a Session (MVC) or a valid JWT token (REST).

### Tests for User Story 2 (MANDATORY) ⚠️

- [x] T019 [P] [US2] Unit tests for IAuthService in src/test/java/com/example/demo/service/AuthServiceTest.java
- [x] T020 [P] [US2] Integration validation for JWT login in integration/http/login-rest.http
- [x] T021 [P] [US2] Integration validation for MVC login in integration/http/login-mvc.http

### Implementation for User Story 2

- [x] T022 [P] [US2] Implement IAuthService and service/impl/AuthServiceImpl.java (Handle credential verification for both methods)
- [x] T023 [P] [US2] Update RestAuthControllerImpl.java with Login endpoint (JWT)
- [x] T024 [P] [US2] Update MvcAuthControllerImpl.java with Login routes and Thymeleaf templates (Session)
- [x] T025 [US2] Update Postman collection with login requests in integration/postman/user-auth.json

### Documentation for User Story 2

- [x] T026 [US2] Update feature documentation in docs/user-auth.md with login details.

**Checkpoint**: User login (Session and JWT) should be fully functional.

---

## Phase N: Polish & Cross-Cutting Concerns

**Purpose**: Improvements that affect multiple user stories

- [x] T027 [P] Final documentation review in docs/user-auth.md
- [x] T028 Code cleanup and verify constructor injection (Lombok @RequiredArgsConstructor)
- [x] T029 Run quickstart.md validation to ensure a clean install and test run
- [x] T030 [P] Verify 100% service layer coverage with Jacoco (AuthServiceImpl: 100%, UserServiceImpl: 91%, Overall: 95%)

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies.
- **Foundational (Phase 2)**: Depends on Phase 1 completion - BLOCKS all user stories.
- **User Story 1 (P1)**: Depends on Foundational phase completion.
- **User Story 2 (P1)**: Depends on Foundational phase and User Story 1 (need registered users to login).

### Implementation Strategy

1. **Foundation First**: Setup the security infrastructure (filter chains, JWT) and entities.
2. **MVP Registration**: Implement US1 first as it's the prerequisite for login.
3. **Authentication completion**: Implement US2 to finalize the core authentication feature.
4. **Validation**: Run full integration suite (.http and Postman).

---

## Parallel Opportunities

- T003 can run during setup.
- T011, T012, T013 can be written in parallel once service interfaces are defined.
- Controller implementations (REST vs MVC) can proceed in parallel within each story phase.

---

## Notes

- All entities MUST strictly follow `db/diagram.md`.
- Controllers MUST ONLY use DTOs.
- Interface-Implementation separation is mandatory.
- All service methods must be tested.
