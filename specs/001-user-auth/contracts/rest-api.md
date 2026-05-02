# REST API Contract: User Authentication

**Base URL**: `/api`

## Endpoints

### 1. User Registration
- **URL**: `POST /auth/register`
- **Description**: Creates a new user account.
- **Request Body**:
  ```json
  {
    "username": "jdoe",
    "email": "jdoe@example.com",
    "password": "password123",
    "bio": "I love games!"
  }
  ```
- **Response (201 Created)**:
  ```json
  {
    "id": 1,
    "username": "jdoe",
    "email": "jdoe@example.com",
    "role": "user"
  }
  ```
- **Error (400 Bad Request)**: Validation failed or email/username already exists.

### 2. User Login
- **URL**: `POST /auth/login`
- **Description**: Authenticates a user and returns a JWT.
- **Request Body**:
  ```json
  {
    "identifier": "jdoe@example.com", 
    "password": "password123"
  }
  ```
  *(Note: `identifier` can be either username or email as per FR-004)*
- **Response (200 OK)**:
  ```json
  {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "type": "Bearer",
    "expiresIn": 604800
  }
  ```
- **Error (401 Unauthorized)**: Invalid credentials.
