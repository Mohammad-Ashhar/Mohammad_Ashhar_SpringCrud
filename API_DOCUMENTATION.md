# Student Management API Documentation

## Base URL
```
http://localhost:8080/students
```

## Authentication
No authentication required (educational project)

---

## Endpoints

### 1. Get All Students

**Request**
```http
GET /students
```

**Response** (200 OK)
```json
[
  {
    "id": 1,
    "name": "Alice Johnson",
    "email": "alice@example.com",
    "course": "Computer Science"
  },
  {
    "id": 2,
    "name": "Bob Smith",
    "email": "bob@example.com",
    "course": "Mathematics"
  }
]
```

---

### 2. Get Single Student by ID

**Request**
```http
GET /students/{id}
```

**Example**
```http
GET /students/1
```

**Response** (200 OK)
```json
{
  "id": 1,
  "name": "Alice Johnson",
  "email": "alice@example.com",
  "course": "Computer Science"
}
```

**Error Response** (404 Not Found)
```json
{
  "status": 404,
  "message": "Student not found",
  "details": {
    "id": "No student found with ID 999"
  }
}
```

---

### 3. Create New Student

**Request**
```http
POST /students
Content-Type: application/json
```

**Body**
```json
{
  "name": "Charlie Brown",
  "email": "charlie@example.com",
  "course": "Physics"
}
```

**Response** (201 Created)
```json
{
  "id": 3,
  "name": "Charlie Brown",
  "email": "charlie@example.com",
  "course": "Physics"
}
```

**Error Response** (400 Bad Request)
```json
{
  "status": 400,
  "message": "Validation failed",
  "details": {
    "name": "Name is required and must be between 2-255 characters",
    "email": "Email is required and must be valid",
    "course": "Course is required"
  }
}
```

---

### 4. Update Student

**Request**
```http
PUT /students/{id}
Content-Type: application/json
```

**Example**
```http
PUT /students/1
```

**Body**
```json
{
  "name": "Alice Johnson Updated",
  "email": "alice.new@example.com",
  "course": "Data Science"
}
```

**Response** (200 OK)
```json
{
  "id": 1,
  "name": "Alice Johnson Updated",
  "email": "alice.new@example.com",
  "course": "Data Science"
}
```

**Errors**
- 404: Student not found
- 400: Validation failed

---

### 5. Delete Student

**Request**
```http
DELETE /students/{id}
```

**Example**
```http
DELETE /students/1
```

**Response** (204 No Content)
```
[empty body]
```

**Error Response** (404 Not Found)
```json
{
  "status": 404,
  "message": "Student not found",
  "details": {
    "id": "No student found with ID 999"
  }
}
```

---

## Request/Response Examples

### Using cURL

**Create Student**
```bash
curl -X POST http://localhost:8080/students \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","email":"john@example.com","course":"Computer Science"}'
```

**Get All Students**
```bash
curl http://localhost:8080/students
```

**Update Student**
```bash
curl -X PUT http://localhost:8080/students/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Jane Doe","email":"jane@example.com","course":"Physics"}'
```

**Delete Student**
```bash
curl -X DELETE http://localhost:8080/students/1
```

### Using JavaScript Fetch

**Create Student**
```javascript
fetch('/students', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({
    name: 'John Doe',
    email: 'john@example.com',
    course: 'Computer Science'
  })
})
.then(res => res.json())
.then(data => console.log('Created:', data));
```

**Get All Students**
```javascript
fetch('/students')
  .then(res => res.json())
  .then(data => console.log('All students:', data));
```

---

## Validation Rules

### Name
- Required
- Minimum length: 2 characters
- Maximum length: 255 characters
- Cannot be only whitespace

### Email
- Required
- Must be valid email format
- Must be unique in database
- Pattern: `^[A-Za-z0-9+_.-]+@(.+)$`

### Course
- Required
- Minimum length: 2 characters
- Maximum length: 255 characters
- Cannot be only whitespace

---

## Status Codes

| Code | Meaning | Usage |
|------|---------|-------|
| 200 | OK | Successful GET, PUT operations |
| 201 | Created | Successful POST operation |
| 204 | No Content | Successful DELETE operation |
| 400 | Bad Request | Validation errors |
| 404 | Not Found | Resource not found |
| 500 | Server Error | Internal server error |

---

## Error Response Format

All errors follow this structure:
```json
{
  "status": 400,
  "message": "Human-readable error message",
  "details": {
    "field_name": "Specific error for this field"
  }
}
```

---

## Rate Limiting
No rate limiting implemented (educational project)

---

## CORS Policy
CORS enabled for all origins (educational project)

---

## Performance

- **Connection Pool**: 2-10 connections (HikariCP)
- **Cache**: Disabled for fresh data
- **Response Time**: <100ms average (depends on database)
- **Max Students**: No limit (depends on database capacity)

---

## Example Database Records

```sql
-- Insert sample students
INSERT INTO students (name, email, course) VALUES
('Alice Johnson', 'alice@example.com', 'Computer Science'),
('Bob Smith', 'bob@example.com', 'Mathematics'),
('Charlie Brown', 'charlie@example.com', 'Physics'),
('Diana Prince', 'diana@example.com', 'Chemistry'),
('Eve Wilson', 'eve@example.com', 'Biology');
```

---

**API Created by**: MOHAMMAD ASHHAR  
**Version**: 1.0.0  
**Last Updated**: April 29, 2026
