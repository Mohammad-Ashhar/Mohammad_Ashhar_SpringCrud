# Student Management — Spring Boot + JDBC + PostgreSQL

A RESTful CRUD application built with **Spring Boot 3**, **JdbcTemplate** (no ORM/Hibernate),
and **PostgreSQL**. Follows layered architecture: Controller → Service → Repository.

---

## Project Structure

```
student-management/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/example/studentmanagement/
    │   │   ├── StudentManagementApplication.java   ← Entry point
    │   │   ├── model/
    │   │   │   └── Student.java                    ← Entity class
    │   │   ├── repository/
    │   │   │   ├── StudentRepository.java          ← Interface
    │   │   │   └── StudentRepositoryImpl.java      ← JDBC implementation
    │   │   ├── service/
    │   │   │   ├── StudentService.java             ← Interface
    │   │   │   └── StudentServiceImpl.java         ← Business logic
    │   │   ├── controller/
    │   │   │   ├── StudentController.java          ← REST endpoints
    │   │   │   └── GlobalExceptionHandler.java     ← Error handling (specific!)
    │   │   └── exception/
    │   │       └── StudentNotFoundException.java   ← Custom 404 exception
    │   └── resources/
    │       ├── application.properties              ← DB config (env-driven)
    │       └── schema.sql                          ← Auto-creates table
    └── test/
        └── java/com/example/studentmanagement/
            └── StudentServiceTest.java             ← Mockito unit tests
```

---

## Prerequisites

| Tool | Version |
|------|---------|
| Java | 17+ |
| Maven | 3.8+ |
| PostgreSQL | 13+ |

---

## Setup

### 1. Create the PostgreSQL database

```sql
CREATE DATABASE studentdb;
```

### 2. Configure credentials (env vars)

Set these before running — no secrets baked into the source:

```bash
export DB_HOST=localhost
export DB_PORT=5432
export DB_NAME=studentdb
export DB_USER=postgres
export DB_PASSWORD=your_password
```

(All of these have sensible defaults in `application.properties` if you don't set them.)

### 3. Run the application

```bash
mvn spring-boot:run
```

`schema.sql` runs automatically on startup and creates the `students` table.

---

## API Endpoints

Base URL: `http://localhost:8080`

| Method | Path             | Body          | Success         | Errors                       |
|--------|------------------|---------------|-----------------|------------------------------|
| POST   | `/students`      | Student JSON  | 201 + Location  | 400 (validation), 409 (dup)  |
| GET    | `/students`      | —             | 200             | —                            |
| GET    | `/students/{id}` | —             | 200             | 404                          |
| PUT    | `/students/{id}` | Student JSON  | 200             | 400, 404, 409                |
| DELETE | `/students/{id}` | —             | 204 No Content  | 404                          |

### Examples

**Create**
```bash
curl -i -X POST http://localhost:8080/students \
  -H "Content-Type: application/json" \
  -d '{"name":"Alice Johnson","email":"alice@example.com","course":"Computer Science"}'
```

**Get all**
```bash
curl http://localhost:8080/students
```

**Get by id**
```bash
curl http://localhost:8080/students/1
```

**Update**
```bash
curl -X PUT http://localhost:8080/students/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Alice J.","email":"alice.new@example.com","course":"Data Science"}'
```

**Delete**
```bash
curl -i -X DELETE http://localhost:8080/students/1
# HTTP/1.1 204 No Content
```

---

## Error Response Format

All errors return JSON in a consistent shape:

```json
{
  "timestamp": "2026-04-29T09:30:00Z",
  "status": 404,
  "error": "Not Found",
  "message": "Student not found with id: 999"
}
```

For validation errors, a `details` map is included:

```json
{
  "timestamp": "2026-04-29T09:30:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "details": { "email": "Email should be valid" }
}
```

---

## Running Tests

```bash
mvn test
```

---

## Key Dependencies

| Dependency | Purpose |
|-----------|---------|
| `spring-boot-starter-web` | REST API (Jackson, Tomcat) |
| `spring-boot-starter-jdbc` | JdbcTemplate (no ORM) |
| `postgresql` | PostgreSQL JDBC driver |
| `spring-boot-starter-validation` | `@Valid`, `@NotBlank`, `@Email` |
| `spring-boot-starter-test` | JUnit 5 + Mockito |
