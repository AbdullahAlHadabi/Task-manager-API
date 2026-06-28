# Task Manager API

A production-ready REST API built with Java 17 and Spring Boot 3.5.
Users can register, login securely, create tasks with priorities and 
due dates, assign them to categories, and track progress.

## Tech Stack

- Java 17
- Spring Boot 3.5
- Spring Security 6 with JWT Authentication
- Microsoft SQL Server
- JPA / Hibernate
- Docker & Docker Compose
- Maven
- Lombok

## Architecture
Controller → Service → Repository → Database

- **Controller** — handles HTTP requests and responses
- **Service** — contains all business logic
- **Repository** — handles all database operations
- **DTO** — controls what data is exposed (passwords never returned)
- **Entity** — maps Java classes to database tables automatically

## API Endpoints

### Auth
| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | /api/auth/register | Register new user | No |
| POST | /api/auth/login | Login and get JWT token | No |

### Tasks
| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | /api/tasks | Create task | Yes |
| GET | /api/tasks/user/{userId} | Get all tasks for user | Yes |
| GET | /api/tasks/user/{userId}/status/{status} | Filter by status | Yes |
| GET | /api/tasks/{id} | Get single task | Yes |
| PUT | /api/tasks/{id} | Update task | Yes |
| PATCH | /api/tasks/{id}/status | Update status only | Yes |
| DELETE | /api/tasks/{id} | Delete task | Yes |
| GET | /api/tasks/user/{userId}/stats | Get task statistics | Yes |

### Categories
| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | /api/categories | Create category | Yes |
| GET | /api/categories | Get all categories | Yes |
| GET | /api/categories/{id} | Get category by id | Yes |
| PUT | /api/categories/{id} | Update category | Yes |
| DELETE | /api/categories/{id} | Delete category | Yes |

### Users
| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| POST | /api/users | Create user | No |
| GET | /api/users | Get all users | Yes |
| GET | /api/users/{id} | Get user by id | Yes |
| PUT | /api/users/{id} | Update user | Yes |
| DELETE | /api/users/{id} | Delete user | Yes |

## How to Run with Docker

Make sure Docker Desktop is running, then:

```bash
docker-compose up --build
```

The API will be available at `http://localhost:8080`
The database runs automatically inside Docker — no setup needed.

To stop:
```bash
docker-compose down
```

## How to Run Locally Without Docker

1. Install Java 17 and Maven
2. Install Microsoft SQL Server
3. Create a database called `taskmanager_db`
4. Create a SQL Server login:
```sql
CREATE LOGIN taskmanager_user WITH PASSWORD = 'TaskManager123!';
USE taskmanager_db;
CREATE USER taskmanager_user FOR LOGIN taskmanager_user;
ALTER ROLE db_owner ADD MEMBER taskmanager_user;
```
5. Update `application.properties` with your server details
6. Run the application from IntelliJ or with `mvn spring-boot:run`

## How to Test the API

### Step 1 — Register
POST http://localhost:8080/api/auth/register

Content-Type: application/json
{
  "username": "john",
  "email": "john@email.com",
  "password": "password123"
}

### Step 2 — Login and copy the token
POST http://localhost:8080/api/auth/login

Content-Type: application/json
{
  "username": "john",
  "password": "password123"
}

### Step 3 — Use the token in all protected requests
Authorization: Bearer \<your-token-here\>

### Step 4 — Create a task
POST http://localhost:8080/api/tasks

Authorization: Bearer \<your-token-here\>

Content-Type: application/json
{
  "title": "My first task",
  "description": "Building something real",
  "status": "TODO",
  "priority": "HIGH",
  "dueDate": "2025-12-01",
  "userId": 1
}

## Security

- Passwords hashed with BCrypt — never stored in plain text
- JWT tokens expire after 24 hours
- Protected endpoints return 401 without a valid token
- Passwords never returned in API responses
- Input validation on all request bodies

## Built By

Fresh graduate — Full Stack + Database track
Codeline by Rihal — Oman
