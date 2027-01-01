# Auth API — Spring Boot & MySQL

A clean, layered RESTful authentication backend built with **Java 17**, **Spring Boot**, **Spring Data JPA**, and **MySQL 8**. Implements secure password hashing with **BCrypt**, DTO-based contracts using Java `record`s, input validation, and centralized exception handling.

---

## ✨ Features
- **User Registration (`POST /auth/register`)** — validates input, checks duplicate emails (`409 Conflict`), hashes passwords with BCrypt, and persists users to MySQL.
- **User Login (`POST /auth/login`)** — verifies credentials via `BCryptPasswordEncoder.matches()` and returns a generic `401 Unauthorized` message for both unknown emails and wrong passwords (prevents user enumeration).
- **Fetch User (`GET /auth/users/{id}`)** — retrieves safe user data (`UserResponse`) without exposing password hashes; returns `404 Not Found` if missing.
- **DTO Separation** — Java `record` DTOs ensure password hashes are never returned in API responses.
- **Validation & Global Error Handling** — `@Valid` request validation and `@RestControllerAdvice` return consistent JSON errors (`400`, `401`, `404`, `409`).
- **Environment-based Secrets** — database password is read from `${DB_PASSWORD}` and never hardcoded in source control.

---

## 🛠️ Tech Stack
- **Language:** Java 17
- **Framework:** Spring Boot 4, Spring Web MVC, Spring Data JPA
- **Security (Hashing):** BCrypt (`spring-security-crypto`)
- **Validation:** Jakarta Bean Validation (`spring-boot-starter-validation`)
- **Database:** MySQL 8 (`mysql-connector-j`)
- **Build & Tools:** Maven, Lombok, Postman, Git/GitHub

---

## 📁 Project Structure
```text
src/main/java/com/example/authapi/
├── config/       # AppConfig (PasswordEncoder @Bean)
├── controller/   # AuthController (HTTP layer)
├── dto/          # RegisterRequest, LoginRequest, UserResponse
├── entity/       # User (@Entity mapped to `users` table)
├── exception/    # Custom exceptions, ErrorResponse, GlobalExceptionHandler
├── repository/   # UserRepository (JpaRepository + derived queries)
└── service/      # AuthService (pure business logic, no HTTP imports)
```

---

## 📡 API Endpoints

| Method | Endpoint | Success | Error Codes |
|---|---|---|---|
| `POST` | `/auth/register` | `201 Created` | `400 Bad Request`, `409 Conflict` |
| `POST` | `/auth/login` | `200 OK` | `400 Bad Request`, `401 Unauthorized` |
| `GET` | `/auth/users/{id}` | `200 OK` | `404 Not Found` |

### Sample Request — `POST /auth/register`
```json
{
  "name": "Ram",
  "email": "ram@gmail.com",
  "password": "secret"
}
```

### Sample Response — `201 Created`
```json
{
  "id": 1,
  "name": "Ram",
  "email": "ram@gmail.com"
}
```

### Sample Validation Error — `400 Bad Request`
```json
{
  "name": "Name is required",
  "email": "Email format is invalid",
  "password": "Password must be at least 6 characters"
}
```

### Sample Error Response — `401 / 404 / 409`
```json
{
  "status": 401,
  "message": "Invalid email or password",
  "timestamp": "2027-01-01T23:20:00"
}
```

---

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Maven
- MySQL 8+

### 1. Create the Database
```sql
CREATE DATABASE auth_api;
```

### 2. Set Environment Variable
Set `DB_PASSWORD` to your local MySQL root password:
- **IntelliJ:** `Edit Configurations → Environment variables → DB_PASSWORD=your_password`
- **Windows (PowerShell):**
  ```powershell
  $env:DB_PASSWORD="your_password"
  ```

### 3. Run the Application
```bash
mvn spring-boot:run
```
The API starts at `http://localhost:8080`.

---

## 🔜 Planned Improvements
- Stateless authentication with **Spring Security** and **JWT**
- Protected endpoints (e.g., `GET /auth/me`)
- Unit & integration tests with **JUnit 5** and **Mockito**