# Troubleshooting Guide

## Common Issues and Solutions

---

## 1. Database Connection Issues

### Problem: "Connection refused"
```
org.postgresql.util.PSQLException: Connection to localhost:5432 refused.
```

**Solutions:**
1. Verify PostgreSQL is installed and running
   ```bash
   # Windows
   Get-Service postgresql-x64-14
   
   # macOS
   brew services list | grep postgres
   ```

2. Check database credentials in `application.properties`
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/studentdb
   spring.datasource.username=postgres
   spring.datasource.password=postgres
   ```

3. Create database if it doesn't exist
   ```bash
   psql -U postgres -c "CREATE DATABASE studentdb;"
   ```

4. Verify PostgreSQL is listening on port 5432
   ```bash
   # Windows
   netstat -ano | findstr :5432
   ```

---

### Problem: "Database does not exist"
```
FATAL: database "studentdb" does not exist
```

**Solution:**
```bash
# Connect to PostgreSQL default database
psql -U postgres

# Create the database
CREATE DATABASE studentdb;

# Verify
\l  # List all databases
```

---

### Problem: "Authentication failed for user"
```
FATAL: password authentication failed for user "postgres"
```

**Solutions:**
1. Reset PostgreSQL password (Windows)
   ```bash
   # Stop PostgreSQL service
   net stop postgresql-x64-14
   
   # Start without authentication
   pg_ctl start -D "C:\Program Files\PostgreSQL\14\data" -o "-p 5432"
   
   # Connect and change password
   psql -U postgres
   ALTER USER postgres PASSWORD 'postgres';
   ```

2. Update credentials in `application.properties` to match your setup

---

## 2. Application Startup Issues

### Problem: "Port 8080 already in use"
```
Address already in use: bind
```

**Solutions:**
1. Change port in `application.properties`
   ```properties
   server.port=8081
   ```

2. Kill process using port 8080 (Windows)
   ```powershell
   Get-Process -Id (Get-NetTCPConnection -LocalPort 8080).OwningProcess | Stop-Process -Force
   ```

3. Kill process using port 8080 (macOS/Linux)
   ```bash
   kill -9 $(lsof -t -i :8080)
   ```

---

### Problem: "Maven command not found"
```
mvn : The term 'mvn' is not recognized
```

**Solutions:**
1. Add Maven to PATH
   ```powershell
   $env:MAVEN_HOME = "C:\path\to\apache-maven-3.9.15"
   $env:Path += ";$env:MAVEN_HOME\bin"
   ```

2. Verify Maven installation
   ```bash
   mvn -version
   ```

3. Add to system PATH permanently (Windows)
   - Right-click "This PC" → Properties
   - Advanced system settings
   - Environment Variables
   - Edit PATH and add Maven bin folder

---

### Problem: "Java not found"
```
'java' is not recognized as internal or external command
```

**Solutions:**
1. Set JAVA_HOME
   ```powershell
   $env:JAVA_HOME = "C:\Program Files\Java\jdk-21.0.11"
   $env:Path += ";$env:JAVA_HOME\bin"
   ```

2. Verify Java installation
   ```bash
   java -version
   ```

3. Add to system PATH permanently if needed

---

### Problem: "Cannot create bean"
```
Error creating bean with name 'studentServiceImpl': Unsatisfied dependency
```

**Solutions:**
1. Check if database is running and accessible
2. Verify all dependencies in `pom.xml`
3. Run `mvn clean install`
4. Check application logs for specific error

---

## 3. Build Issues

### Problem: "Build failure: compilation error"
```
[ERROR] COMPILATION ERROR : 
[ERROR] error: cannot find symbol
```

**Solutions:**
1. Clean and rebuild
   ```bash
   mvn clean install -DskipTests
   ```

2. Update dependencies
   ```bash
   mvn dependency:resolve
   mvn dependency:tree
   ```

3. Check Java version matches `pom.xml`
   ```xml
   <java.version>21</java.version>
   ```

4. Verify all required files exist in `src/main/java`

---

### Problem: "Test failures during build"
```
Tests run: 5, Failures: 1, Errors: 0, Skipped: 0
```

**Solutions:**
1. Skip tests and run application
   ```bash
   mvn clean spring-boot:run -DskipTests
   ```

2. Run specific test
   ```bash
   mvn test -Dtest=StudentServiceTest#testCreateStudent
   ```

3. View test output
   ```bash
   mvn test -X  # Debug mode
   ```

---

## 4. Frontend Issues

### Problem: "CSS not loading"
- Static files not found in browser (check developer tools)

**Solutions:**
1. Verify files exist in `src/main/resources/static/`
2. Clear browser cache (Ctrl+Shift+Delete)
3. Check file names (case-sensitive)
4. Verify paths in HTML are relative

---

### Problem: "JavaScript errors in console"
```
Uncaught SyntaxError: Unexpected token
```

**Solutions:**
1. Open Developer Tools (F12)
2. Check Console tab for specific errors
3. Fix syntax errors in `app.js`
4. Verify all API endpoints are correct

---

### Problem: "API requests return 404"

**Solutions:**
1. Verify backend is running (`http://localhost:8080` accessible)
2. Check endpoint URL in `app.js` (should be `/students`)
3. Verify controller mapping in `StudentController.java`
4. Check request method (GET, POST, PUT, DELETE)

---

### Problem: "Form validation not working"

**Solutions:**
1. Check browser console for JavaScript errors
2. Verify `ValidationUtil.java` logic
3. Ensure form IDs match JavaScript selectors
4. Test with curl first to isolate issue

---

## 5. Database Schema Issues

### Problem: "Table doesn't exist"
```
ERROR: relation "students" does not exist
```

**Solutions:**
1. Check if schema.sql ran on startup
2. Manually run schema.sql
   ```bash
   psql -U postgres -d studentdb -f src/main/resources/schema.sql
   ```

3. Verify table exists
   ```sql
   \dt  -- List all tables
   SELECT * FROM students;
   ```

---

### Problem: "Column constraint violation"
```
ERROR: duplicate key value violates unique constraint "students_email_key"
```

**Solution:**
- Email column is unique; cannot insert duplicate emails
- Use different email or delete existing record
```sql
DELETE FROM students WHERE email = 'duplicate@example.com';
```

---

## 6. Docker Issues

### Problem: "Docker build fails"

**Solutions:**
1. Ensure Docker is installed and running
2. Check Dockerfile syntax
   ```bash
   docker build -t student-manager:latest .
   ```

3. View build logs
   ```bash
   docker build -t student-manager:latest . -v
   ```

---

### Problem: "Container won't start"

**Solutions:**
1. Check logs
   ```bash
   docker logs container-name
   ```

2. Verify environment variables
   ```bash
   docker run -e DB_HOST=postgres student-manager:latest
   ```

---

## 7. Replit Database Connection

### Problem: "Cannot connect to Replit PostgreSQL"

**Solutions:**
1. Get connection string from Replit
2. Update `application.properties`
   ```properties
   spring.datasource.url=jdbc:postgresql://your-replit-host:5432/your-db?sslmode=require
   spring.datasource.username=your-username
   spring.datasource.password=your-password
   ```

3. Ensure SSL is enabled for remote connection
   ```properties
   DB_SSLMODE=require
   ```

4. Test connection with psql
   ```bash
   psql -h your-replit-host -U your-username -d your-db
   ```

---

## 8. Performance Issues

### Problem: "Application running slowly"

**Solutions:**
1. Check database query performance
   ```sql
   EXPLAIN ANALYZE SELECT * FROM students;
   ```

2. Add database indexes
   ```sql
   CREATE INDEX idx_students_email ON students(email);
   CREATE INDEX idx_students_course ON students(course);
   ```

3. Monitor active connections
   ```sql
   SELECT * FROM pg_stat_activity;
   ```

---

## 9. Security Issues

### Problem: "Database password visible in logs"

**Solution:**
- Use environment variables, never hardcode passwords
```properties
# ❌ Bad
spring.datasource.password=postgres

# ✅ Good
spring.datasource.password=${DB_PASSWORD:postgres}
```

---

## 10. Version Conflicts

### Problem: "Spring version mismatch"

**Solutions:**
1. Check `pom.xml` version
2. Update Spring Boot version
   ```xml
   <version>3.2.0</version>
   ```

3. Update all dependencies
   ```bash
   mvn versions:display-dependency-updates
   ```

---

## Getting More Help

1. **Check Application Logs**
   - Look in console output for detailed error messages
   - Enable DEBUG logging in `application.properties`

2. **Database Logs**
   ```bash
   # View PostgreSQL logs
   tail -f /var/log/postgresql/postgresql.log
   ```

3. **Browser Developer Tools**
   - F12 to open
   - Check Console, Network, Elements tabs
   - Look for 404, CORS, or syntax errors

4. **Common Resources**
   - [Spring Boot Documentation](https://spring.io/projects/spring-boot)
   - [PostgreSQL Documentation](https://www.postgresql.org/docs/)
   - [Maven Help](https://maven.apache.org/guides/)

---

**Last Updated**: April 29, 2026  
**Maintained by**: MOHAMMAD ASHHAR

If your issue isn't listed, please:
1. Check the application logs
2. Search online for the error message
3. Consult Spring Boot and PostgreSQL documentation
