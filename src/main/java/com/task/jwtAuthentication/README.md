This project is a Spring Boot–based User Management Service that provides secure user authentication
and authorization using JWT (JSON Web Tokens). It supports user registration, login, and 
authenticated CRUD operations on users, backed by an H2 in-memory database.

The application follows industry best practices such as layered architecture, DTO usage, Spring Security filter chains, and stateless authentication.

🛠 Tech Stack

Java 17

Spring Boot 4.x

Spring Web

Spring Security

JWT (HS256)

Spring Data JPA

H2 In-Memory Database

Maven

BCrypt Password Encoding

📂 Project Structure
src/main/java/com/task/jwtAuthentication
│
├── controller
│   ├── AuthController.java
│   └── UserController.java
│
├── dto
│   ├── LoginRequest.java
│   ├── RegisterRequest.java
│   ├── UserResponse.java
│
├── entity
│   └── User.java
│
├── repository
│   └── UserRepository.java
│
├── security
│   ├── SecurityConfig.java
│   ├── JwtAuthenticationFilter.java
│   ├── JwtService.java
│   └── CustomUserDetailsService.java
│
├── service
│   └── UserService.java
│
├── exception
│   └── GlobalExceptionHandler.java
│
└── JwtAuthenticationApplication.java

🔐 Authentication Flow (JWT)

User registers using /api/auth/register

Password is BCrypt hashed before storing

User logs in using /api/auth/login

On successful authentication:

JWT is generated using HS256

Username and roles are embedded as claims

Client sends JWT in every request:

Authorization: Bearer <JWT_TOKEN>


JwtAuthenticationFilter:

Extracts token

Validates signature & expiry

Loads user from DB

Sets SecurityContext

The application is stateless — no server-side sessions.

📡 API Endpoints
🔓 Public Endpoints
Register User
POST /api/auth/register

{
"username": "aakash123",
"password": "Test@123",
"fullName": "Aakash Singh",
"email": "aakash@example.com"
}

Login
POST /api/auth/login

{
"username": "aakash123",
"password": "Test@123"
}

🔒 Protected Endpoints (JWT Required)
Get Logged-in User
GET /api/users/me
Authorization: Bearer <JWT>

Get All Users
GET /api/users
Authorization: Bearer <JWT>

Get User by ID
GET /api/users/{id}
Authorization: Bearer <JWT>

Update User
PUT /api/users/{id}
Authorization: Bearer <JWT>

{
"fullName": "Updated Name",
"email": "updated@example.com"
}

Delete User
DELETE /api/users/{id}
Authorization: Bearer <JWT>

⚠️ Validation & Error Handling

Username and email are unique

Passwords are stored only in hashed form

Invalid requests return structured error responses

Sample Error Response
{
"message": "User already exists",
"errorCode": "USER_EXISTS"
}


Handled centrally using @RestControllerAdvice.

🗄 Database Configuration

H2 In-Memory Database

Automatically created at startup

Schema generated via JPA entities

Ideal for testing and demos