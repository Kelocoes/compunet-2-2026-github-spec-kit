# Research: User Authentication

This document consolidates findings for the "User Authentication" feature implementation using Spring Boot 4.0.3 and dual authentication mechanisms.

## Decision 1: Spring Security Multiple Filter Chains
- **Decision**: Define two `@Bean SecurityFilterChain` in `SecurityConfig`.
- **Rationale**: The user requires distinct behavior for `/mvc/**` (form login, sessions, Thymeleaf) and `/api/**` (stateless, JWT). Spring Security allows ordering multiple chains using `@Order`.
- **Alternatives considered**: Single filter chain with conditional logic (rejected: more complex and less secure).

## Decision 2: JWT Implementation with Spring Boot 4.0.3
- **Decision**: Use `jjwt-api` (0.12.3+) with a custom `JwtFilter` and `JwtProvider`.
- **Rationale**: Spring Security's native OAuth2/JWT resource server is powerful but can be overkill for a custom JWT implementation. A custom filter allows precise control over the `/api/**` prefix.
- **Alternatives considered**: Spring Security Resource Server (rejected: requires more configuration for custom JWT payload logic).

## Decision 3: Relational DB Mapping for Role-Permission
- **Decision**: Use JPA `@ManyToMany` between `Role` and `Permission` as defined in `db/diagram.md`.
- **Rationale**: Direct alignment with the database schema is a constitutional mandate (Principle VI).
- **Alternatives considered**: None (Mandated by constitution).

## Decision 4: Password Hashing
- **Decision**: Use `BCryptPasswordEncoder` (Spring Security default).
- **Rationale**: Industry standard for secure hashing as required by FR-005 and FR-007.

## Decision 5: Session/Token Expiration Configuration
- **Decision**: Configure JWT `exp` claim for 7 days and Spring Session `max-inactive-interval` for 2 hours.
- **Rationale**: Alignment with clarified requirements in `spec.md`.
