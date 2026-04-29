# Developer Guide

## Project Overview

This is a complete Spring Boot 3 student management application with a modern architecture and responsive UI. This guide covers development setup, coding standards, and contribution guidelines.

**Created by**: MOHAMMAD ASHHAR

---

## Technology Stack

### Backend
- **Framework**: Spring Boot 3.2.0
- **Language**: Java 21 LTS
- **Build Tool**: Maven 3.9.15
- **Database**: PostgreSQL 14+
- **Connection Pool**: HikariCP

### Frontend
- **HTML5**: Semantic markup
- **CSS3**: Custom styling with variables
- **JavaScript**: Vanilla ES6+ (no frameworks)

### Testing
- **Unit Tests**: JUnit 5
- **Integration Tests**: Testcontainers (optional)

---

## Development Setup

### 1. Clone/Extract Project
```bash
cd Mohammad_Ashhar_SpringCrud
```

### 2. Set Environment Variables
```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21.0.11"
$env:MAVEN_HOME = "C:\Users\lenovo\Downloads\apache-maven-3.9.15"
$env:Path += ";$env:MAVEN_HOME\bin"
```

### 3. Create PostgreSQL Database
```bash
psql -U postgres

CREATE DATABASE studentdb;
```

### 4. Run Application
```bash
mvn clean spring-boot:run
```

Access at: `http://localhost:8080`

---

## Project Structure

```
src/main/java/com/example/studentmanagement/
├── StudentManagementApplication.java    # Spring Boot entry point
├── controller/
│   └── StudentController.java          # REST endpoints
│   └── GlobalExceptionHandler.java      # Error handling
├── service/
│   ├── StudentService.java             # Service interface
│   └── StudentServiceImpl.java          # Service implementation
├── repository/
│   ├── StudentRepository.java          # Repository interface
│   └── StudentRepositoryImpl.java       # Custom JDBC implementation
├── model/
│   └── Student.java                    # Domain model/Entity
├── exception/
│   └── StudentNotFoundException.java    # Custom exception
├── dto/
│   ├── StudentRequestDTO.java          # Request DTO
│   └── StudentResponseDTO.java         # Response DTO
└── util/
    ├── ValidationUtil.java             # Validation utilities
    └── LoggerUtil.java                 # Logging utilities

src/main/resources/
├── application.properties               # Configuration
├── schema.sql                          # Database schema
└── static/
    ├── index.html                      # Frontend HTML
    ├── app.js                          # Frontend logic
    └── styles.css                      # Frontend styling

src/test/java/com/example/studentmanagement/
└── StudentServiceTest.java             # Unit tests
```

---

## Architecture Explanation

### Layered Architecture Pattern

```
┌─────────────────────────┐
│   Frontend (Browser)    │  HTML, CSS, JavaScript
├─────────────────────────┤
│  REST Controller Layer  │  Handles HTTP requests/responses
├─────────────────────────┤
│  Service Layer          │  Business logic, validation
├─────────────────────────┤
│  Repository Layer       │  Data access, SQL queries
├─────────────────────────┤
│  Database               │  PostgreSQL
└─────────────────────────┘
```

### Benefits
- **Separation of Concerns**: Each layer has single responsibility
- **Testability**: Easy to test each layer independently
- **Maintainability**: Changes in one layer don't affect others
- **Scalability**: Can add caching, authentication layers easily

---

## Code Standards

### Java Naming Conventions
```java
class StudentService { }

void updateStudent() { }

String studentName = "John";

private static final int MAX_STUDENTS = 1000;
```

### Javadoc Comments
```java
/**
 * Retrieves a student by ID from the database
 * 
 * @param id The student ID to retrieve
 * @return The Student object if found
 * @throws StudentNotFoundException if student not found
 */
public Student getStudentById(Long id) {
}
```

### Exception Handling
```java
try {
    student = studentService.createStudent(dto);
} catch (IllegalArgumentException e) {
    return ResponseEntity.badRequest().build();
} catch (Exception e) {
    logger.error("Unexpected error", e);
    return ResponseEntity.status(500).build();
}
```

---

## Adding New Features

### Example: Add Student Export to CSV

#### 1. Update Service Interface
```java
byte[] exportStudentsToCSV() throws IOException;
```

#### 2. Implement in Service
```java
@Override
public byte[] exportStudentsToCSV() throws IOException {
    List<Student> students = getAllStudents();
    return csvBytes;
}
```

#### 3. Add Controller Endpoint
```java
@GetMapping("/export/csv")
public ResponseEntity<byte[]> exportCSV() {
    byte[] content = studentService.exportStudentsToCSV();
    return ResponseEntity.ok()
        .header("Content-Disposition", "attachment; filename=students.csv")
        .body(content);
}
```

#### 4. Update Frontend
```javascript
document.getElementById('exportBtn').addEventListener('click', () => {
    fetch('/students/export/csv')
        .then(res => res.blob())
        .then(blob => {
            const url = window.URL.createObjectURL(blob);
            const a = document.createElement('a');
            a.href = url;
            a.download = 'students.csv';
            a.click();
        });
});
```

---

## Database Development

### Schema Updates

Create migration files:
```sql
ALTER TABLE students ADD COLUMN created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP;

ALTER TABLE students ADD COLUMN updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP;
```

### Sample Data

Insert test data:
```sql
INSERT INTO students (name, email, course) VALUES
('Test User', 'test@example.com', 'Computer Science'),
('Sample Student', 'sample@example.com', 'Mathematics');
```

---

## Testing Guidelines

### Unit Testing Example
```java
@Test
void testCreateStudentWithValidData() {
    StudentRequestDTO dto = new StudentRequestDTO(
        "John Doe", 
        "john@example.com", 
        "CS"
    );
    
    Student result = studentService.createStudent(dto);
    
    assertNotNull(result.getId());
    assertEquals("John Doe", result.getName());
}

@Test
void testCreateStudentWithInvalidEmail() {
    StudentRequestDTO dto = new StudentRequestDTO(
        "John Doe", 
        "invalid-email", 
        "CS"
    );
    
    assertThrows(IllegalArgumentException.class, () -> {
        studentService.createStudent(dto);
    });
}
```

### Running Tests
```bash
mvn test

mvn test -Dtest=StudentServiceTest

mvn test jacoco:report
```

---

## Frontend Development

### Adding a New UI Component

1. **Update HTML** (index.html)
```html
<div class="component">
    <button id="newBtn">New Feature</button>
</div>
```

2. **Add CSS** (styles.css)
```css
#newBtn {
    padding: 10px;
    background: var(--primary);
    color: white;
    border: none;
    border-radius: 6px;
    cursor: pointer;
}
```

3. **Add JavaScript** (app.js)
```javascript
document.getElementById('newBtn').addEventListener('click', async () => {
    
});
```

---

## Debugging Tips

### Enable Debug Logging
```properties
# application.properties
logging.level.root=INFO
logging.level.com.example.studentmanagement=DEBUG
logging.level.org.springframework.web=DEBUG
```

### Debug Mode
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--debug"
```

### Database Debugging
```sql
SELECT * FROM pg_stat_activity;

\d students

SELECT COUNT(*) FROM students;
```

---

## Performance Optimization

### Database Queries
```java
for (Student s : students) {
    Course course = courseService.getByCourseId(s.getCourseId());
}

List<Course> courses = courseService.getAll();
Map<Long, Course> courseMap = courses.stream()
    .collect(Collectors.toMap(Course::getId, c -> c));
```

### Frontend Performance
```javascript
for (let i = 0; i < 1000; i++) {
    document.body.innerHTML += `<div>${data[i]}</div>`;
}

let html = '';
for (let i = 0; i < 1000; i++) {
    html += `<div>${data[i]}</div>`;
}
document.body.innerHTML = html;
```

---

## Common Issues & Solutions

### Issue: "Connection Refused"
**Solution**:
```bash
psql -U postgres -c "SELECT 1"

```

### Issue: "Port 8080 already in use"
**Solution**:
```bash
server.port=8081

Get-Process -Id (Get-NetTCPConnection -LocalPort 8080).OwningProcess | Stop-Process
```

### Issue: Maven build fails
**Solution**:
```bash
mvn clean

mvn dependency:resolve

mvn clean install
```

---

## Deployment

### Build JAR
```bash
mvn clean package
```

### Run JAR
```bash
java -jar target/student-management-*.jar
```

### Deploy to Cloud
See individual cloud provider documentation (AWS, Heroku, Azure, etc.)

---

## Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
- [Mozilla MDN Web Docs](https://developer.mozilla.org/)
- [Java 21 Documentation](https://docs.oracle.com/en/java/javase/21/)

---

**Last Updated**: April 29, 2026  
**Maintained by**: MOHAMMAD ASHHAR
