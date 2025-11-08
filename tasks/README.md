# 📝 Task Manager API (Spring Boot + JWT + Validation)

This project is a **backend Task Manager API** built using:

- **Spring Boot**
- **JWT Authentication**
- **Spring Security**
- **BCrypt Password Hashing**
- **DTOs & Bean Validation**
- **Global Error Handling**
- **JPA + H2 (or PostgreSQL)**

It allows users to **register**, **log in**, and **manage their own tasks** securely.

---

## 🚀 Features

| Feature                   | Description                                         |
| ------------------------- | --------------------------------------------------- |
| User Registration         | Create a new user with hashed password              |
| User Login                | Returns a JWT token after successful authentication |
| JWT Protected Routes      | Only logged-in users can access task endpoints      |
| Task CRUD                 | Create, list, update & delete tasks                 |
| DTOs & Validation         | Ensures clean and safe request data                 |
| Global Exception Handling | Consistent and clean error responses                |
| Uses BCrypt               | Passwords stored securely (never in plain text)     |

---

## 📦 Project Structure

```txt
tasks/
├── controller/
│   ├── AuthController.java        # Register & Login
│   └── TaskController.java        # Task CRUD
├── service/
│   ├── AuthService.java           # Authentication logic
│   ├── JwtService.java            # Token creation/validation
│   └── TaskService.java           # Task business logic
├── repository/
│   ├── UserRepository.java
│   └── TaskRepository.java
├── dto/
│   ├── RegisterRequestDTO.java
│   ├── LoginRequestDTO.java
│   ├── AuthResponseDTO.java
│   ├── TaskCreateDTO.java
│   ├── TaskUpdateDTO.java
│   └── TaskResponseDTO.java
├── model/
│   ├── User.java
│   └── Task.java
├── security/
│   ├── JwtAuthenticationFilter.java
│   ├── SecurityConfig.java
│   └── JwtUtils.java
├── exception/
│   ├── ApiError.java
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
└── resources/
    └── application.properties
```

---

## 🧰 Requirements

| Tool                  | Version         |
| --------------------- | --------------- |
| Java                  | 17+             |
| Maven                 | 3.8+            |
| Spring Boot           | 3.x             |
| (Optional) PostgreSQL | If not using H2 |

---

## ⚙️ Configuration

### ✅ Default: H2 In-Memory (No setup required)

`application.properties`:

```properties
spring.datasource.url=jdbc:h2:mem:tasks_db;DB_CLOSE_DELAY=-1;MODE=PostgreSQL
spring.datasource.username=sam
spring.datasource.password=Sam.1985
spring.jpa.hibernate.ddl-auto=update

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

app.jwt.secret=super-secret-key-change-me-please-very-long
app.jwt.expiration-ms=86400000
```

Visit H2 Console:

```txt
http://localhost:8080/h2-console
```

JDBC URL:

```properties
jdbc:h2:mem:tasks_db
```

---

### 🔄 Switching to PostgreSQL (Persistent Storage)

Change `application.properties` to:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/tasksdb
spring.datasource.username=postgres
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

Then create DB:

```sql
CREATE DATABASE tasks_db;
```

---

## 🔐 Authentication Flow

1. User **registers** → password is hashed using **BCrypt**
2. User **logs in** → receives a **JWT token**
3. User sends token in header to access protected endpoints:

```txt
Authorization: Bearer <token>
```

---

## 🧪 API Endpoints

### ✅ Register

```txt
POST /auth/register
```

```json
{
  "fullName": "John Doe",
  "email": "john@example.com",
  "password": "mypassword123"
}
```

**Response:** `201 Created`

---

### 🔑 Login

```txt
POST /auth/login
```

```json
{
  "email": "john@example.com",
  "password": "my1password"
}
```

**Response:**

```json
{
  "token": "eyJhbGciOiJIUzI1NiIsIn..."
}
```

> Save this token!

---

### ➕ Create Task _(Requires JWT)_

```txt
POST /api/tasks
Authorization: Bearer <token>
```

```json
{
  "title": "Finish Week 11 Notes",
  "description": "Complete JWT and Spring Security section",
  "dueAt": "2030-01-01T12:00:00"
}
```

---

### 📋 List Tasks

```txt
GET /api/tasks
Authorization: Bearer <token>
```

---

### ✏️ Update Task

```txt
PATCH /api/tasks/{id}
Authorization: Bearer <token>
```

```json
{ "completed": true }
```

---

### ❌ Delete Task

```txt
DELETE /api/tasks/{id}
Authorization: Bearer <token>
```

---

## 🛡 Error Response Format

Example validation error:

```json
{
  "timestamp": "2025-01-01T08:00:00Z",
  "status": 400,
  "message": "title: Title must be at least 3 characters",
  "path": "/api/tasks"
}
```

---

## 🎯 Learning Outcomes

By working with this project, you will learn:

- How to hash passwords securely
- How JWT authentication works
- How to create & validate DTOs
- How to protect API routes with Spring Security
- How to build clean controller → service → repository architecture

---
