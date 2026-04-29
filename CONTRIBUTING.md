# Contributing to Student Management System

## Overview

This document provides guidelines for contributing to the Student Management System. Thank you for your interest in improving this project!

**Created by**: MOHAMMAD ASHHAR

---

## Code of Conduct

- Be respectful and professional
- Provide constructive feedback
- Test your changes thoroughly
- Document your changes
- Avoid plagiarism - write original code

---

## Getting Started

### 1. Fork and Clone
```bash
git clone https://github.com/yourusername/Mohammad_Ashhar_SpringCrud.git
cd Mohammad_Ashhar_SpringCrud
```

### 2. Create Feature Branch
```bash
git checkout -b feature/your-feature-name
```

### 3. Set Up Development Environment
```bash
# Install dependencies
mvn clean install

# Create local database
createdb studentdb
```

### 4. Make Your Changes
```bash
# Edit files
# Test your changes
mvn test
```

### 5. Commit Changes
```bash
git add .
git commit -m "Add: brief description of changes"
```

### 6. Push and Create Pull Request
```bash
git push origin feature/your-feature-name
```

---

## Commit Message Guidelines

Follow conventional commit format:

```
<type>: <subject>

<body>

<footer>
```

### Types
- **feat**: A new feature
- **fix**: A bug fix
- **docs**: Documentation only changes
- **style**: Changes that don't affect code meaning
- **refactor**: Code change that neither fixes bug nor adds feature
- **perf**: Code change that improves performance
- **test**: Adding missing tests
- **chore**: Changes to build process or dependencies

### Examples
```
feat: Add student export to CSV functionality
fix: Resolve email validation regex error
docs: Update API documentation
refactor: Extract validation logic to utility class
perf: Optimize database query with indexes
```

---

## Pull Request Process

1. **Before submitting PR**:
   - Ensure code follows project standards
   - Run tests: `mvn test`
   - Build successfully: `mvn clean install`
   - Update documentation if needed

2. **PR Description should include**:
   - What changes were made
   - Why these changes were made
   - How to test the changes
   - Screenshots (if UI changes)

3. **PR Template**:
   ```markdown
   ## Description
   Brief description of changes
   
   ## Type of Change
   - [ ] Bug fix
   - [ ] New feature
   - [ ] Breaking change
   - [ ] Documentation update
   
   ## Testing Done
   - Tested with X scenario
   - No regressions identified
   
   ## Checklist
   - [ ] Code follows project standards
   - [ ] Tests pass (mvn test)
   - [ ] Documentation updated
   - [ ] No duplicate code
   ```

---

## Coding Standards

### Java Code Style

```java
// Class declaration
public class StudentService {
    
    // Constants
    private static final int DEFAULT_PAGE_SIZE = 10;
    
    // Fields
    private final StudentRepository repository;
    
    // Constructor
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }
    
    // Public methods
    public Student getStudent(Long id) {
        // Implementation
    }
    
    // Private methods
    private void validate(Student student) {
        // Implementation
    }
}
```

### Naming Conventions
- **Classes**: PascalCase (`StudentService`)
- **Methods**: camelCase (`createStudent()`)
- **Variables**: camelCase (`studentName`)
- **Constants**: UPPER_SNAKE_CASE (`MAX_STUDENTS`)
- **Booleans**: Start with `is` or `has` (`isActive`, `hasError`)

### Formatting
- Indentation: 4 spaces
- Line length: Max 100 characters
- Braces: Always use, even for single statements
- Comments: Meaningful, not stating the obvious

---

## Testing Requirements

### Unit Tests
```java
@Test
void shouldCreateStudentSuccessfully() {
    // Arrange
    StudentRequestDTO dto = new StudentRequestDTO(
        "John Doe",
        "john@example.com",
        "Computer Science"
    );
    
    // Act
    Student result = studentService.createStudent(dto);
    
    // Assert
    assertNotNull(result.getId());
    assertEquals("John Doe", result.getName());
}
```

### Test Coverage
- Minimum 70% code coverage
- Test happy paths and error cases
- Use meaningful test names

### Running Tests
```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=StudentServiceTest

# Generate coverage report
mvn test jacoco:report
```

---

## Documentation Standards

### Javadoc Comments
```java
/**
 * Creates a new student in the database
 * 
 * @param request The student request DTO containing student data
 * @return The created student with assigned ID
 * @throws IllegalArgumentException if validation fails
 */
public Student createStudent(StudentRequestDTO request) {
    // Implementation
}
```

### Inline Comments
```java
// ✅ Good: Explains WHY
// Validate email uniqueness before save to prevent duplicate key constraint
emailValidator.checkUniqueness(email);

// ❌ Bad: States the obvious
// Check if email is valid
emailValidator.checkUniqueness(email);
```

### README Updates
- Update if you add new features
- Include usage examples
- Keep sections up-to-date

---

## Feature Request Process

### Proposing New Features

1. **Check existing issues** to avoid duplicates
2. **Create detailed description**:
   - Problem statement
   - Proposed solution
   - Example use cases
   - Potential implementation approach

3. **Example**:
   ```
   Title: Add Student Import from CSV
   
   Problem: Currently can only add students one at a time
   
   Proposed Solution: Add endpoint to import students from CSV file
   
   Use Cases:
   - Bulk registration for semester start
   - Data migration from other systems
   
   Implementation:
   - Add CSV parsing library to pom.xml
   - Create endpoint POST /students/import
   - Validate each row before insert
   ```

---

## Bug Report Process

### Reporting Bugs

1. **Check existing issues** first
2. **Provide detailed information**:
   - Steps to reproduce
   - Expected behavior
   - Actual behavior
   - Screenshots/logs
   - Environment (OS, Java version, etc.)

3. **Example**:
   ```
   Title: Email validation accepts invalid formats
   
   Steps to Reproduce:
   1. Open application
   2. Try to create student with email "test@test"
   3. Submit form
   
   Expected: Validation error shown
   Actual: Student created successfully
   
   Environment:
   - OS: Windows 11
   - Java: 21.0.11
   - Spring Boot: 3.2.0
   ```

---

## Code Review Guidelines

### Reviewing Others' Code

- Be constructive and respectful
- Suggest improvements, not demands
- Reference coding standards
- Ask clarifying questions
- Approve when satisfied

### Example Review Comment
```
✅ Great use of lambda expression here!

Minor suggestion: Consider extracting this validation 
to ValidationUtil as we have similar logic elsewhere.

Reference: See StudentServiceImpl line 45
```

### Responding to Reviews

- Address all comments
- Explain your decisions
- Ask for clarification if needed
- Request re-review after changes

---

## Architecture Guidelines

### Adding New Features

1. **Maintain Layered Architecture**
   ```
   UI (HTML/CSS/JS)
   ↓
   Controller (REST endpoints)
   ↓
   Service (Business logic)
   ↓
   Repository (Data access)
   ↓
   Database
   ```

2. **Follow Single Responsibility Principle**
   - Each class has one reason to change
   - Keep methods focused

3. **Use Dependency Injection**
   ```java
   // ✅ Good
   @Service
   public class StudentService {
       private final StudentRepository repository;
       
       public StudentService(StudentRepository repository) {
           this.repository = repository;
       }
   }
   ```

4. **Handle Exceptions Properly**
   - Use specific exceptions
   - Provide meaningful messages
   - Log appropriately

---

## Performance Considerations

### Database Queries
- Use indexes for frequently queried columns
- Avoid N+1 query problems
- Batch operations when possible

### Frontend Optimization
- Minimize DOM manipulation
- Use event delegation
- Cache where appropriate

### General
- Profile before optimizing
- Document performance changes
- Include benchmarks in PR

---

## Security Considerations

### Input Validation
- Validate all user inputs
- Sanitize before database
- Use parameterized queries

### Authentication/Authorization
- Use environment variables for secrets
- Never commit passwords
- Implement rate limiting

### SQL Injection Prevention
```java
// ❌ Bad
String query = "SELECT * FROM students WHERE email = '" + email + "'";

// ✅ Good
String query = "SELECT * FROM students WHERE email = ?";
// Use PreparedStatement with parameterized queries
```

---

## Updating Dependencies

### When to Update
- Security patches: Always
- Minor updates: Quarterly
- Major updates: Discuss with team

### Process
```bash
# Check available updates
mvn versions:display-dependency-updates

# Update specific dependency
mvn versions:use-latest-versions

# Run tests after update
mvn test
```

---

## Documentation to Maintain

- **README.md**: Project overview and setup
- **DEVELOPER_GUIDE.md**: Development setup
- **API_DOCUMENTATION.md**: API endpoints
- **TROUBLESHOOTING.md**: Common issues
- **Javadoc**: Code-level documentation

---

## Community

- Be respectful to all contributors
- Help review others' PRs
- Answer questions helpfully
- Share knowledge

---

## Licensing

By contributing, you agree that your contributions will be licensed under the same license as the project.

---

## Questions?

- Check existing issues and documentation
- Open a discussion/issue
- Contact project maintainer

---

**Thank you for contributing!**

**Project Maintainer**: MOHAMMAD ASHHAR  
**Last Updated**: April 29, 2026
