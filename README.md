[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/Z_YIysN-)
<img src="https://docencia.xaviersastre.cat/Moduls/DWES/img/Spring_Boot_Documentation_Header_1200x200px_with_Xavier_Sastre_Mug_and_Logo_ajustat.png" alt="Spring Boot Header"/>

[![Built with Spring-Boot](https://img.shields.io/badge/Built%20with-SpringBoot-green?&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Java 17](https://img.shields.io/badge/Java-17-orange?logo=java&logoColor=white)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.6+-blue?logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![Swagger](https://img.shields.io/badge/Swagger-OpenAPI%203.0-85EA2D?logo=swagger&logoColor=white)](https://swagger.io/)

# DWES JWT Authentication Server - Extension

> **Activity**: JWT Server Extension with New Features  
> **Module**: Server-Side Web Development (DWES)  
> **Academic Year**: 2025-2026

---

## 👤 Author

**Arezo Halimi**

- **Email**: bhalimi@cifpfbmoll.eu
- **Submission Date**: February 4, 2025

---

## 📋 Project Description

This project is an extension of the JWT authentication server built with Spring Boot. Two new features have been added: **Tasks** and **Notes** with complete JWT protection and ownership validation.

### Main Features:
- ✅ Complete Task system with priorities, statuses, and due dates
- ✅ Complete Note system with categories, favorites, and colors
- ✅ All endpoints protected with JWT authentication
- ✅ Each user can only access their own data (ownership validation)
- ✅ HTTP file included for easy API testing with VS Code
- ✅ Swagger UI for interactive API documentation (+2 bonus points)

### Base Project

The original project provides:
- ✅ JWT (JSON Web Tokens) authentication
- ✅ User registration and login
- ✅ Endpoint protection with Spring Security
- ✅ User management with Spring Data JPA
- ✅ Support for SQLite and PostgreSQL

### New Features Implemented

- [x] **Task System (Tasks)** - Personal task management with priorities, statuses, and due dates
- [ ] **User Profiles System** - Extended profile information
- [x] **Note System (Notes)** - Private notes with categories, favorites, and colors
- [ ] **Comments System** - Comments on resources

> I implemented the **Task System** because it allows managing daily tasks with priorities (LOW, MEDIUM, HIGH), statuses (TODO, IN_PROGRESS, DONE), and optional due dates. I also added the **Note System** to organize personal information with categories (PERSONAL, WORK, STUDY, OTHER), favorites functionality, and custom colors for better visualization.

---

## 🚀 Technologies Used

### Core
- **Java**: 17
- **Spring Boot**: 3.1.5
- **Maven**: Dependency management

### Spring Framework
- **Spring Boot Web**: REST API
- **Spring Security**: Authentication and authorization
- **Spring Data JPA**: Data persistence
- **Spring Validation**: Data validation

### Security
- **JWT (jjwt)**: 0.11.5 - Token generation and validation
- **BCrypt**: Password encryption

### Database
- **SQLite**: Default database (zero configuration)
- **PostgreSQL**: Alternative database (`postgres` profile)
- **Hibernate**: ORM and dialect management

### Utilities
- **Lombok**: 1.18.42 - Boilerplate code reduction

### Documentation
- **Springdoc OpenAPI**: 2.2.0 - Automatic API documentation
- **Swagger UI**: Interactive API testing interface

---

## 📦 Prerequisites

### Option 1: Development with GitHub Codespaces (Recommended ⭐)

**No installation required!** This project includes Dev Container configuration.

1. Fork the repository
2. Open the repository with Codespaces
3. Wait for initialization (Java 17, Maven, and all dependencies will be installed automatically)
4. Run `mvn spring-boot:run`

**Codespace Advantages:**
- ✅ Java 17 pre-installed
- ✅ Maven configured automatically
- ✅ VS Code extensions for Java and Spring Boot
- ✅ Port 8080 accessible automatically
- ✅ Same environment used for grading

### Option 2: Local Development

If you prefer to work locally, you will need:
- **Java JDK 17** or higher
- **Maven 3.6+**
- **Git**
- (Optional) **PostgreSQL** if you want to use PostgreSQL instead of SQLite

---

## 🔧 Installation and Configuration

### 1. Clone the repository

```bash
git clone [REPOSITORY_URL]
cd [PROJECT_FOLDER]
```

### 2. Configure the database

#### SQLite (Default)

No additional configuration required. The database is automatically created at `database.db` in the project root.

#### PostgreSQL (Optional)

```bash
# Create database
createdb dwes_jwt

# Run with postgres profile
mvn spring-boot:run -Dspring-boot.run.profiles=postgres
```

### 3. Install dependencies and compile

```bash
mvn clean install
```

---

## ▶️ Running the Application

### Quick Start Verification ✅

Run these commands to verify your project works correctly:

```bash
# 1. Clean any old database
rm -f database.db

# 2. Build the project
mvn clean compile

# 3. Run the project
mvn spring-boot:run

# 4. Test registration (in a new terminal - should create database.db file)
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"test","email":"test@test.com","password":"test123"}'

# 5. Verify database file was created
ls -la database.db
```

**Expected Results:**
- Step 4 should return: `{"message":"User registered successfully"}`
- Step 5 should show the `database.db` file exists with size > 0

### With Maven

```bash
mvn spring-boot:run
```

### With Java

```bash
mvn package
java -jar target/dwes-jwt-server-1.0.0.jar
```

The application will run at: **http://localhost:8080**

### Accessing Swagger UI (API Documentation) 📚

Once the application is running, you can access the interactive API documentation:

| Environment | Swagger UI URL |
|-------------|----------------|
| **Local** | `http://localhost:8080/swagger-ui.html` |
| **Codespaces** | `https://<your-codespace-url>-8080.app.github.dev/swagger-ui/index.html` |

**API Docs JSON:** `/v3/api-docs`

#### How to Use Swagger UI with JWT:

1. **Register a user:**
   - Expand the **Authentication** section
   - Click on `POST /api/auth/register`
   - Click "Try it out"
   - Enter user details and click "Execute"

2. **Login to get token:**
   - Click on `POST /api/auth/login`
   - Click "Try it out"
   - Enter credentials and click "Execute"
   - Copy the `token` value from the response

3. **Authorize Swagger:**
   - Click the **🔓 Authorize** button (top right)
   - Paste your token (without "Bearer " prefix)
   - Click "Authorize" then "Close"

4. **Test protected endpoints:**
   - Now you can test Tasks and Notes endpoints
   - All requests will include your JWT token automatically

---

## 📚 API Documentation

### Original Endpoints (Authentication)

#### Register a user
```bash
POST /api/auth/register
Content-Type: application/json

{
  "username": "testuser",
  "password": "password123",
  "email": "test@example.com"
}
```

**Response (200 OK):**
```json
{
  "message": "User registered successfully"
}
```

#### Login
```bash
POST /api/auth/login
Content-Type: application/json

{
  "username": "testuser",
  "password": "password123"
}
```

**Response (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "username": "testuser",
  "email": "test@example.com",
  "role": "USER"
}
```

---

## 🆕 New Features

---

### 📌 Task System (Tasks)

Allows users to manage their personal tasks with priorities, due dates, and completion status. Each user can only view and modify their own tasks.

#### Task Model

| Field | Type | Description |
|-------|------|-------------|
| `id` | Long | Unique identifier (auto-generated) |
| `title` | String | Task title (required, 1-100 characters) |
| `description` | String | Detailed description (optional, max 1000 characters) |
| `status` | TaskStatus | Status: `TODO`, `IN_PROGRESS`, `DONE` |
| `priority` | TaskPriority | Priority: `LOW`, `MEDIUM`, `HIGH` |
| `dueDate` | LocalDateTime | Due date (optional) |
| `completed` | Boolean | Indicates if task is completed (default: false) |
| `createdAt` | LocalDateTime | Creation date (auto-generated) |
| `updatedAt` | LocalDateTime | Last update date (auto-generated) |
| `user` | User | Task owner (ManyToOne relationship) |

#### Task Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/tasks` | Create a new task |
| GET | `/api/tasks` | Get all user's tasks |
| GET | `/api/tasks/{id}` | Get a task by ID |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |
| PATCH | `/api/tasks/{id}/complete` | Mark a task as completed |

#### cURL Examples - Tasks

##### Create a new task
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Complete JWT Assignment",
    "description": "Implement the task system with all endpoints",
    "status": "TODO",
    "priority": "HIGH",
    "dueDate": "2025-02-15T18:00:00"
  }'
```

**Response (201 Created):**
```json
{
  "id": 1,
  "title": "Complete JWT Assignment",
  "description": "Implement the task system with all endpoints",
  "status": "TODO",
  "priority": "HIGH",
  "dueDate": "2025-02-15T18:00:00",
  "completed": false,
  "createdAt": "2025-02-03T10:30:00",
  "updatedAt": "2025-02-03T10:30:00"
}
```

##### Get all tasks
```bash
curl -X GET http://localhost:8080/api/tasks \
  -H "Authorization: Bearer YOUR_TOKEN"
```

##### Get task by ID
```bash
curl -X GET http://localhost:8080/api/tasks/1 \
  -H "Authorization: Bearer YOUR_TOKEN"
```

##### Update a task
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated Task Title",
    "description": "Updated description",
    "status": "IN_PROGRESS",
    "priority": "MEDIUM",
    "dueDate": "2025-02-20T12:00:00"
  }'
```

##### Mark task as completed
```bash
curl -X PATCH http://localhost:8080/api/tasks/1/complete \
  -H "Authorization: Bearer YOUR_TOKEN"
```

##### Delete a task
```bash
curl -X DELETE http://localhost:8080/api/tasks/1 \
  -H "Authorization: Bearer YOUR_TOKEN"
```

---

### 📝 Note System (Notes)

Allows users to create and manage private notes organized by categories, with favorites functionality and custom colors.

#### Note Model

| Field | Type | Description |
|-------|------|-------------|
| `id` | Long | Unique identifier (auto-generated) |
| `title` | String | Note title (required, 1-100 characters) |
| `content` | String | Note content (max 10000 characters) |
| `category` | NoteCategory | Category: `PERSONAL`, `WORK`, `STUDY`, `OTHER` |
| `favorite` | Boolean | Indicates if it's a favorite (default: false) |
| `color` | String | Color for visualization (optional, max 20 characters) |
| `createdAt` | LocalDateTime | Creation date (auto-generated) |
| `updatedAt` | LocalDateTime | Last update date (auto-generated) |
| `user` | User | Note owner (ManyToOne relationship) |

#### Note Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/notes` | Create a new note |
| GET | `/api/notes` | Get all user's notes |
| GET | `/api/notes/{id}` | Get a note by ID |
| PUT | `/api/notes/{id}` | Update a note |
| DELETE | `/api/notes/{id}` | Delete a note |
| GET | `/api/notes/favorites` | Get all favorite notes |
| GET | `/api/notes/category/{category}` | Filter notes by category |

#### cURL Examples - Notes

##### Create a new note
```bash
curl -X POST http://localhost:8080/api/notes \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Spring Boot Notes",
    "content": "Spring Boot makes it easy to create stand-alone applications...",
    "category": "STUDY",
    "favorite": true,
    "color": "#FFD700"
  }'
```

**Response (201 Created):**
```json
{
  "id": 1,
  "title": "Spring Boot Notes",
  "content": "Spring Boot makes it easy to create stand-alone applications...",
  "category": "STUDY",
  "favorite": true,
  "color": "#FFD700",
  "createdAt": "2025-02-03T10:30:00",
  "updatedAt": "2025-02-03T10:30:00"
}
```

##### Get all notes
```bash
curl -X GET http://localhost:8080/api/notes \
  -H "Authorization: Bearer YOUR_TOKEN"
```

##### Get favorite notes
```bash
curl -X GET http://localhost:8080/api/notes/favorites \
  -H "Authorization: Bearer YOUR_TOKEN"
```

##### Filter by category
```bash
curl -X GET http://localhost:8080/api/notes/category/WORK \
  -H "Authorization: Bearer YOUR_TOKEN"
```

##### Update a note
```bash
curl -X PUT http://localhost:8080/api/notes/1 \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated Spring Boot Notes",
    "content": "Updated content with more details...",
    "category": "STUDY",
    "favorite": true,
    "color": "#FF6347"
  }'
```

##### Delete a note
```bash
curl -X DELETE http://localhost:8080/api/notes/1 \
  -H "Authorization: Bearer YOUR_TOKEN"
```

---

## 🧪 Testing and Validation

### Testing with Swagger UI - RECOMMENDED ⭐

The easiest way to test the API is using Swagger UI:

1. Start the application: `mvn spring-boot:run`
2. Open Swagger UI:
   - **Local**: `http://localhost:8080/swagger-ui.html`
   - **Codespaces**: `https://<your-codespace-url>-8080.app.github.dev/swagger-ui/index.html`
3. Register a user with `POST /api/auth/register`
4. Login with `POST /api/auth/login` to get a token
5. Click the **🔓 Authorize** button and enter your token
6. Test any endpoint directly from the interface

**Swagger Features:**
- 📖 Complete and interactive documentation
- 🔐 JWT authentication support
- 🧪 Real-time testing
- ✅ Visible validations

### Testing with REST Client (VS Code)

This project includes an `api-tests.http` file in the project root that allows testing all endpoints directly from VS Code.

#### Setup

1. **Install REST Client Extension:**
   - Open VS Code Extensions (`Ctrl+Shift+X`)
   - Search for "**REST Client**" by Huachao Mao
   - Install the extension

2. **Open the test file:**
   - Open `api-tests.http` in the project root

3. **Run the tests:**
   - Click "Send Request" that appears above each `###` block
   - After login, copy the token and replace `YOUR_TOKEN_HERE` in the `@token` variable

#### Contents of api-tests.http

The file includes tests for:
- ✅ **Auth**: Register and Login
- ✅ **Users**: Get all users, Get by ID
- ✅ **Tasks**: Complete CRUD + Complete task
- ✅ **Notes**: Complete CRUD + Favorites + Filter by category
- ✅ **Error cases**: Missing fields, Invalid values, Non-existent IDs

### Testing with cURL

#### Complete Test Flow

```bash
# 1. Clean database and start fresh
rm -f database.db

# 2. Start the application (in terminal 1)
mvn spring-boot:run

# 3. Open a new terminal (terminal 2) and run these tests:

# Register a new user
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "test_user",
    "password": "Test123!",
    "email": "test@example.com"
  }'

# Login and get the token (copy the token from response)
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "test_user",
    "password": "Test123!"
  }'

# Set your token (replace YOUR_TOKEN with the actual token)
export TOKEN="YOUR_TOKEN"

# Create a task
curl -X POST http://localhost:8080/api/tasks \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test Task",
    "description": "Testing the API",
    "status": "TODO",
    "priority": "HIGH",
    "dueDate": "2025-02-15T18:00:00"
  }'

# Get all tasks
curl -X GET http://localhost:8080/api/tasks \
  -H "Authorization: Bearer $TOKEN"

# Create a note
curl -X POST http://localhost:8080/api/notes \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test Note",
    "content": "This is a test note",
    "category": "PERSONAL",
    "favorite": true,
    "color": "#FFD700"
  }'

# Get all notes
curl -X GET http://localhost:8080/api/notes \
  -H "Authorization: Bearer $TOKEN"

# Get favorite notes
curl -X GET http://localhost:8080/api/notes/favorites \
  -H "Authorization: Bearer $TOKEN"
```

---

## 📁 Project Structure

```
src/main/java/cat/xaviersastre/jwtserver/
├── config/
│   └── OpenApiConfig.java           ← NEW (Swagger configuration)
├── controller/
│   ├── AuthController.java          ← UPDATED (Swagger annotations)
│   ├── UserController.java
│   ├── TaskController.java          ← NEW
│   ├── NoteController.java          ← NEW
│   └── ValidationExceptionHandler.java
├── dto/
│   ├── TaskRequest.java             ← NEW
│   ├── TaskResponse.java            ← NEW
│   ├── NoteRequest.java             ← NEW
│   ├── NoteResponse.java            ← NEW
│   ├── LoginRequest.java
│   ├── RegisterRequest.java
│   ├── JwtResponse.java
│   ├── MessageResponse.java
│   ├── UpdateUserRequest.java
│   └── UserResponse.java
├── model/
│   ├── User.java
│   ├── Task.java                    ← NEW
│   ├── Note.java                    ← NEW
│   └── enums/
│       ├── TaskStatus.java          ← NEW
│       ├── TaskPriority.java        ← NEW
│       └── NoteCategory.java        ← NEW
├── repository/
│   ├── UserRepository.java
│   ├── TaskRepository.java          ← NEW
│   └── NoteRepository.java          ← NEW
├── service/
│   ├── AuthService.java
│   ├── UserService.java
│   ├── TaskService.java             ← NEW
│   └── NoteService.java             ← NEW
└── security/
    ├── SecurityConfig.java          ← UPDATED (CORS + Swagger paths)
    ├── JwtTokenUtil.java
    ├── JwtAuthenticationFilter.java
    └── CustomUserDetailsService.java

Project Root:
├── api-tests.http                   ← NEW (HTTP test collection)
├── pom.xml                          ← UPDATED (Springdoc dependency)
├── README.md
└── database.db                      ← Auto-created when running
```

### Implemented Components

#### Configuration
- **OpenApiConfig.java** - Swagger/OpenAPI configuration with JWT Bearer authentication

#### Controllers
- **TaskController.java** - REST endpoint management for tasks (CRUD + complete) with Swagger annotations
- **NoteController.java** - REST endpoint management for notes (CRUD + favorites + category filter) with Swagger annotations
- **AuthController.java** - Updated with Swagger annotations

#### Models (JPA Entities)
- **Task.java** - Task entity with ManyToOne relationship to User
- **Note.java** - Note entity with ManyToOne relationship to User
- **enums/TaskStatus.java** - Enum: `TODO`, `IN_PROGRESS`, `DONE`
- **enums/TaskPriority.java** - Enum: `LOW`, `MEDIUM`, `HIGH`
- **enums/NoteCategory.java** - Enum: `PERSONAL`, `WORK`, `STUDY`, `OTHER`

#### Repositories
- **TaskRepository.java** - Methods: `findByUserOrderByCreatedAtDesc`, `findByIdAndUser`, `findByUserAndStatus`, `findByUserAndPriority`
- **NoteRepository.java** - Methods: `findByUserOrderByCreatedAtDesc`, `findByIdAndUser`, `findByUserAndFavoriteTrueOrderByCreatedAtDesc`, `findByUserAndCategoryOrderByCreatedAtDesc`

#### Services
- **TaskService.java** - Business logic for tasks with ownership validation via `SecurityContextHolder`
- **NoteService.java** - Business logic for notes with ownership validation via `SecurityContextHolder`

#### DTOs
- **TaskRequest.java** - Validations: `@NotBlank` title, `@NotNull` status/priority, `@Size` description
- **TaskResponse.java** - Fields: id, title, description, status, priority, dueDate, completed, createdAt, updatedAt
- **NoteRequest.java** - Validations: `@NotBlank` title, `@NotNull` category, `@Size` content/color
- **NoteResponse.java** - Fields: id, title, content, category, favorite, color, createdAt, updatedAt

#### Test Files
- **api-tests.http** - Complete HTTP request collection to test the API with VS Code REST Client extension

---

## 🔐 Security

### JWT Authentication

All endpoints (except `/api/auth/**`) are protected with JWT authentication.

**How it works:**
1. User logs in (`POST /api/auth/login`) and receives a JWT token
2. The token is included in the `Authorization` header of each request: `Bearer <token>`
3. The server validates the token and allows or denies access

### Implemented Security Measures

- ✅ Passwords encrypted with **BCrypt**
- ✅ JWT tokens with **24 hours** expiration (86400000 ms)
- ✅ Data validation with **Jakarta Validation** (Bean Validation)
- ✅ Users can only access their own data (ownership validation)
- ✅ Endpoints protected with Spring Security
- ✅ Ownership verification on every CRUD operation
- ✅ CORS configured for local and Codespaces environments

### Authorization and Ownership

Each endpoint verifies that the authenticated user (obtained from `SecurityContextHolder`) can only access or modify their own resources:

```java
private User getAuthenticatedUser() {
    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    String username = auth.getName();
    return userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
}
```

When requesting a task or note, ownership is verified:

```java
Task task = taskRepository.findByIdAndUser(id, user)
    .orElseThrow(() -> new RuntimeException("Task not found or not owned by user"));
```

If a user tries to access another user's resources, they receive a `404 Not Found` error.

---

## 📊 Implementation Summary

### Implemented Features

| Feature | Endpoints | Models | DTOs | Repositories | Services |
|---------|-----------|--------|------|--------------|----------|
| **Tasks** | 6 | 1 + 2 enums | 2 | 1 | 1 |
| **Notes** | 7 | 1 + 1 enum | 2 | 1 | 1 |
| **TOTAL** | **13** | **2 + 3 enums** | **4** | **2** | **2** |

### Grading Objectives

- ✅ Models correctly defined: 2 points
- ✅ Functional repositories: 1 point
- ✅ Well-designed DTOs: 1.5 points
- ✅ Services with business logic: 2 points
- ✅ Functional REST controllers: 1.5 points
- ✅ JWT security correctly applied: 1 point
- ✅ Updated documentation: 0.5 points
- ✅ Clean code following conventions: 0.5 points
- **BASE TOTAL**: **/10 points**

**Bonus Points:**
- ✅ Swagger/OpenAPI documentation: +2 points

- **TOTAL WITH BONUS**: **/12 points**

---

## 🤔 Problems Found and Solutions

### Problem 1: SQLite ID Generation

**Description:**  
Initially concerned about `GenerationType.AUTO` compatibility with SQLite.

**Solution:**  
Verified that the existing User entity uses the same strategy and works correctly. Used the same pattern for Task and Note entities.

**Learning:**  
The `hibernate-community-dialects` dependency handles SQLite-specific behaviors automatically.

### Problem 2: Ownership Validation

**Description:**  
Needed to ensure users can only access their own data without exposing other users' information.

**Solution:**  
Implemented `findByIdAndUser()` methods in repositories that combine ID lookup with user verification, returning empty Optional if not owned.

**Learning:**  
Returning 404 instead of 403 for unauthorized access is more secure as it doesn't reveal whether the resource exists.

### Problem 3: Swagger CORS in Codespaces

**Description:**  
Swagger UI showed "Failed to fetch" CORS error when running in GitHub Codespaces.

**Solution:**  
- Added CORS configuration in `SecurityConfig.java` to allow Codespaces URLs
- Configured Swagger to use relative URLs with `server.forward-headers-strategy=framework`
- Set server URL to `/` in `OpenApiConfig.java`

**Learning:**  
When running in environments with forwarded URLs (like Codespaces), relative URLs work better than hardcoded localhost URLs.

---

## 📖 Learnings

### Technical Concepts

- How JWT tokens work and their validation process
- How to implement JPA relationships (ManyToOne)
- How to use DTOs to separate presentation layer from model
- How to handle exceptions in a centralized way
- How to obtain authenticated user from SecurityContextHolder
- How to create HTTP test files for VS Code
- How to configure Swagger/OpenAPI with JWT authentication
- How to handle CORS in Spring Security

### Best Practices

- Separation of concerns (Controller → Service → Repository)
- Data validation at multiple levels
- Not returning sensitive information in response DTOs
- Proper error handling with clear messages
- Ownership validation on every operation
- Interactive API documentation with Swagger

---

## 🔮 Future Improvements

- [ ] Implement **refresh tokens** to renew authentication
- [ ] Add **user roles** (ADMIN, USER, MODERATOR)
- [ ] Implement **pagination** on list endpoints
- [ ] Add advanced **search and filters**
- [ ] Implement **unit tests** with JUnit and Mockito
- [ ] Add **integration tests** with MockMvc
- [ ] Implement **password recovery** via email
- [x] Add **Swagger/OpenAPI** documentation ✅
- [ ] Add **Docker** for deployment
- [ ] Implement **CI/CD** with GitHub Actions

---

## 📄 License

This project was developed as an academic activity for the Server-Side Web Development (DWES) module at CIFP Francesc de Borja Moll.

---

## 🙏 Acknowledgments

- **Xavier Sastre** for the base project and activity instructions
- **Spring Boot** community for excellent documentation
- **REST Client** extension developers for making API testing easy
- **Springdoc** for seamless OpenAPI integration

---

## 📦 Release

**Version**: v1.0.0  
**Release Date**: February 4, 2025

### Release Features:
- ✅ Task system with full CRUD operations
- ✅ Note system with full CRUD operations
- ✅ JWT protection on all new endpoints
- ✅ User ownership validation
- ✅ HTTP test file for VS Code
- ✅ Complete documentation in English
- ✅ Swagger UI with JWT authentication support (+2 bonus points)

### Tested Environments:
- ✅ GitHub Codespaces
- ✅ Local development (SQLite)

---

<div align="center">

**Developed with ❤️ by Arezo Halimi · 2025**

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.1.5-brightgreen?logo=springboot)](https://spring.io/projects/spring-boot)
[![Java](https://img.shields.io/badge/Java-17-orange?logo=java)](https://www.oracle.com/java/)
[![Swagger](https://img.shields.io/badge/Swagger-OpenAPI%203.0-85EA2D?logo=swagger&logoColor=white)](https://swagger.io/)

</div>