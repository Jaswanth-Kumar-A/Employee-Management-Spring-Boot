# Quick Reference Guide - Employee Management System

## Navigation

```bash
# Navigate to project
cd c:\Users\jaswa\Documents\Chola Java Project\employee-management
```

## Build & Run

```bash
# Clean and build
mvn clean install

# Run application
mvn spring-boot:run

# Run tests
mvn test

# Create JAR
mvn clean package

# Run JAR
java -jar target/employee-management-1.0.0.jar
```

## Database Commands

```sql
-- Connect to MySQL
mysql -u root -p

-- Create database
CREATE DATABASE employee_db;

-- Use database
USE employee_db;

-- Create table
CREATE TABLE employee (
    employee_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    address VARCHAR(255),
    salary DOUBLE NOT NULL,
    joining_date DATE NOT NULL
);

-- View data
SELECT * FROM employee;

-- View table structure
DESC employee;
```

## API Testing - cURL Commands

### Create Employee
```bash
curl -X POST http://localhost:8080/api/employees ^
  -H "Content-Type: application/json" ^
  -d "{\"firstName\":\"John\",\"lastName\":\"Doe\",\"address\":\"Hyderabad\",\"salary\":50000,\"joiningDate\":\"2025-01-15\"}"
```

### Get All Employees
```bash
curl -X GET http://localhost:8080/api/employees
```

### Get Employee by ID
```bash
curl -X GET http://localhost:8080/api/employees/1
```

### Update Employee
```bash
curl -X PUT http://localhost:8080/api/employees/1 ^
  -H "Content-Type: application/json" ^
  -d "{\"firstName\":\"John Updated\",\"lastName\":\"Doe\",\"address\":\"Bangalore\",\"salary\":70000,\"joiningDate\":\"2025-01-15\"}"
```

### Delete Employee
```bash
curl -X DELETE http://localhost:8080/api/employees/1
```

## Git Commands

```bash
# Initialize repository
git init

# Configure git
git config user.name "Your Name"
git config user.email "your.email@example.com"

# Add all files
git add .

# Commit changes
git commit -m "Employee Management CRUD using Spring Boot and Spring JDBC"

# Rename branch
git branch -M main

# Add remote
git remote add origin https://github.com/USERNAME/employee-management.git

# Push to GitHub
git push -u origin main

# View status
git status

# View log
git log --oneline
```

## Project URLs

- **Application**: http://localhost:8080
- **API Base URL**: http://localhost:8080/api/employees
- **Postman Collection**: Import `postman_collection.json`

## Application Properties

Edit `src/main/resources/application.properties`:

```properties
# Database
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# Server
server.port=8080

# Logging
logging.level.root=INFO
logging.level.com.example.employeemanagement=DEBUG

# DevTools
spring.devtools.restart.enabled=true
```

## Common Issues

### Issue: MySQL Connection Error
```bash
# Start MySQL
net start MySQL80

# Connect to MySQL
mysql -u root -p
```

### Issue: Port 8080 Already in Use
```properties
# Change port in application.properties
server.port=8081
```

### Issue: Build Fails
```bash
# Clear cache and rebuild
mvn clean install -U -DskipTests
```

### Issue: Java Version Error
```bash
# Check Java version
java -version

# Update JAVA_HOME environment variable
# Verify Maven uses Java 8
mvn -v
```

## Logs

View logs in console during `mvn spring-boot:run`:

```
[INFO] Employee registered successfully with ID: 4
[INFO] Employee retrieved successfully with ID: 4
[INFO] Employee updated successfully with ID: 4
[INFO] Employee deleted successfully with ID: 4
```

## API Response Examples

### Success: Create Employee (201)
```json
{
  "employeeId": 1,
  "firstName": "John",
  "lastName": "Doe",
  "address": "Hyderabad",
  "salary": 50000.0,
  "joiningDate": "2025-01-15"
}
```

### Success: Get All Employees (200)
```json
[
  {
    "employeeId": 1,
    "firstName": "John",
    "lastName": "Doe",
    "address": "Hyderabad",
    "salary": 50000.0,
    "joiningDate": "2025-01-15"
  }
]
```

### Error: Not Found (404)
```json
{
  "timestamp": "2025-05-30T10:30:45",
  "status": 404,
  "error": "Resource Not Found",
  "message": "Employee not found with ID: 999",
  "path": "/api/employees/999"
}
```

### Error: Validation Failed (400)
```json
{
  "timestamp": "2025-05-30T10:30:45",
  "status": 400,
  "error": "Validation Failed",
  "errors": {
    "firstName": "First name is required",
    "salary": "Salary must be positive"
  },
  "path": "/api/employees"
}
```

## File List

```
pom.xml                          - Maven configuration
README.md                        - Full documentation
SETUP_GUIDE.md                   - Setup instructions
PROJECT_SUMMARY.md               - Project overview
QUICK_REFERENCE.md              - This file
postman_collection.json          - Postman collection
.gitignore                       - Git ignore rules

src/main/
  java/com/example/employeemanagement/
    EmployeeManagementApplication.java
    controller/EmployeeController.java
    service/EmployeeService.java
    service/impl/EmployeeServiceImpl.java
    repository/EmployeeRepository.java
    repository/impl/EmployeeRepositoryImpl.java
    model/Employee.java
    dto/EmployeeRequestDTO.java
    dto/EmployeeResponseDTO.java
    mapper/EmployeeRowMapper.java
    exception/ResourceNotFoundException.java
    exception/ErrorResponse.java
    exception/GlobalExceptionHandler.java
  resources/
    application.properties
    schema.sql
```

## Validation Rules Reference

| Field | Type | Validation | Example |
|-------|------|-----------|---------|
| firstName | String | @NotBlank | "John" |
| lastName | String | @NotBlank | "Doe" |
| address | String | @NotBlank | "Hyderabad" |
| salary | Double | @Positive | 50000.0 |
| joiningDate | LocalDate | @NotNull | "2025-01-15" |

## Database Schema Reference

```sql
CREATE TABLE employee (
    employee_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    address VARCHAR(255),
    salary DOUBLE NOT NULL,
    joining_date DATE NOT NULL
);
```

## Spring Boot Annotations Used

- `@SpringBootApplication` - Main application class
- `@RestController` - REST endpoint controller
- `@RequestMapping` - Map URLs
- `@PostMapping` - POST endpoint
- `@GetMapping` - GET endpoint
- `@PutMapping` - PUT endpoint
- `@DeleteMapping` - DELETE endpoint
- `@PathVariable` - Extract from URL
- `@RequestBody` - Extract from request body
- `@Valid` - Enable validation
- `@Service` - Service component
- `@Repository` - Repository component
- `@Autowired` - Dependency injection
- `@ControllerAdvice` - Global exception handler
- `@ExceptionHandler` - Handle exceptions

## Debugging Tips

1. Enable DEBUG logging:
   ```properties
   logging.level.com.example.employeemanagement=DEBUG
   logging.level.org.springframework.jdbc.core=DEBUG
   ```

2. Check database connectivity:
   ```bash
   mysql -u root -p
   USE employee_db;
   SELECT * FROM employee;
   ```

3. Monitor API calls:
   - Use Postman to test
   - Check console logs
   - Review error responses

4. Verify application startup:
   ```
   Started EmployeeManagementApplication
   Tomcat started on port(s): 8080 (http)
   ```

## Performance Tips

- Database connection pooling configured
- Spring JDBC uses PreparedStatements
- DevTools enabled for hot reload
- Logging at INFO level by default

## Security Notes

- Input validation enabled
- SQL injection prevention with PreparedStatements
- No hardcoded secrets in code
- Use environment variables for credentials

## Useful Links

- Spring Boot: https://spring.io/projects/spring-boot
- Spring JDBC: https://spring.io/projects/spring-framework
- MySQL: https://dev.mysql.com/doc/
- Maven: https://maven.apache.org/

---

**Quick Start Summary**:
1. Create database: `mysql < schema.sql`
2. Build: `mvn clean install`
3. Run: `mvn spring-boot:run`
4. Test: Use Postman or cURL
5. Push: Follow git commands

**Version**: 1.0.0
**Last Updated**: May 30, 2025
