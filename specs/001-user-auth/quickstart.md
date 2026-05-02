# Quickstart: User Authentication

## Prerequisites
- Java 17
- Maven
- Database (H2 or PostgreSQL)

## Running the Feature
1. **Database Setup**: Ensure the database is running and `application.properties` is configured.
2. **Build**: `mvn clean install`
3. **Run**: `mvn spring-boot:run`

## Testing
### Integration Tests (.http)
Execute files in `integration/http/`:
- `register.http`: Test user registration.
- `login-rest.http`: Test JWT login.
- `login-mvc.http`: Note: MVC login is best tested via browser or automated UI tests, but `.http` can verify the redirect logic.

### Postman
Import the collection from `integration/postman/user-auth.json`.

### Unit Tests
Run `mvn test` to execute all service layer unit tests (100% coverage mandated).
