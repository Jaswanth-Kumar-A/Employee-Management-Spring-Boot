# Employee Management System - Setup & Deployment Guide

## Complete Setup Instructions

### Prerequisites

1. **Java Development Kit (JDK) 8**
   - Download from: https://www.oracle.com/java/technologies/javase/javase8u211-downloads.html
   - Or use: https://adoptopenjdk.net/?variant=openjdk8

2. **Apache Maven 3.6+**
   - Download from: https://maven.apache.org/download.cgi
   - Verify: `mvn -v`

3. **MySQL Server 8.0+**
   - Download from: https://dev.mysql.com/downloads/mysql/
   - Start MySQL service

4. **Git**
   - Download from: https://git-scm.com/download/win

5. **Postman** (Optional, for API testing)
   - Download from: https://www.postman.com/downloads/

### Step 1: Environment Setup

#### Windows

1. **Set JAVA_HOME**
   - Right-click "This PC" → Properties
   - Click "Advanced system settings"
   - Click "Environment Variables"
   - Click "New" under System variables
   - Variable name: `JAVA_HOME`
   - Variable value: `C:\Program Files\Java\jdk1.8.0_xxx`
   - Click OK

2. **Set MAVEN_HOME**
   - Variable name: `MAVEN_HOME`
   - Variable value: `C:\apache-maven-3.x.x`
   - Click OK

3. **Update PATH**
   - Select "Path" and click "Edit"
   - Add: `%JAVA_HOME%\bin`
   - Add: `%MAVEN_HOME%\bin`
   - Click OK

4. **Verify Installation**
   ```bash
   java -version
   javac -version
   mvn -version
   ```

### Step 2: Database Setup

1. **Start MySQL Service**
   ```bash
   # Windows
   net start MySQL80
   ```

2. **Connect to MySQL**
   ```bash
   mysql -u root -p
   # Enter password: root
   ```

3. **Create Database and Table**
   ```sql
   CREATE DATABASE IF NOT EXISTS employee_db;
   USE employee_db;

   CREATE TABLE IF NOT EXISTS employee (
       employee_id BIGINT PRIMARY KEY AUTO_INCREMENT,
       first_name VARCHAR(100) NOT NULL,
       last_name VARCHAR(100) NOT NULL,
       address VARCHAR(255),
       salary DOUBLE NOT NULL,
       joining_date DATE NOT NULL
   );

   -- Verify table creation
   SHOW TABLES;
   DESC employee;
   ```

### Step 3: Project Preparation

1. **Navigate to Project Directory**
   ```bash
   cd C:\Users\jaswa\Documents\Chola Java Project\employee-management
   ```

2. **Verify Project Structure**
   ```bash
   dir
   ```
   Expected output:
   ```
   pom.xml
   README.md
   postman_collection.json
   .gitignore
   src/
   ```

### Step 4: Build the Project

1. **Clean Build**
   ```bash
   mvn clean install
   ```

   Expected output:
   ```
   [INFO] Building jar: target/employee-management-1.0.0.jar
   [INFO] BUILD SUCCESS
   ```

2. **Troubleshooting Build Issues**
   - If dependencies fail to download:
     ```bash
     mvn clean install -U
     ```
   - Check Maven central repository:
     ```bash
     mvn help:active-profiles
     ```

### Step 5: Run the Application

#### Option 1: Using Maven

```bash
mvn spring-boot:run
```

Expected output:
```
[INFO] Starting EmployeeManagementApplication
[INFO] Tomcat started on port(s): 8080 (http)
[INFO] Started EmployeeManagementApplication
```

#### Option 2: Using JAR File

```bash
java -jar target/employee-management-1.0.0.jar
```

#### Option 3: Using VS Code

1. Install Extension: **Extension Pack for Java**
2. Open project in VS Code
3. Press `F5` to debug
4. Select "Java Application"

### Step 6: Verify Application

1. **Check if server is running**
   ```bash
   curl http://localhost:8080/api/employees
   ```

2. **Expected Response** (if employees exist):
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

### Step 7: Test APIs

#### Using cURL

**Create Employee**
```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d "{\"firstName\":\"Alex\",\"lastName\":\"Brown\",\"address\":\"Pune\",\"salary\":65000,\"joiningDate\":\"2025-04-10\"}"
```

**Get All Employees**
```bash
curl -X GET http://localhost:8080/api/employees
```

**Get Employee by ID**
```bash
curl -X GET http://localhost:8080/api/employees/1
```

**Update Employee**
```bash
curl -X PUT http://localhost:8080/api/employees/1 \
  -H "Content-Type: application/json" \
  -d "{\"firstName\":\"Alex Updated\",\"lastName\":\"Brown\",\"address\":\"Mumbai\",\"salary\":75000,\"joiningDate\":\"2025-04-10\"}"
```

**Delete Employee**
```bash
curl -X DELETE http://localhost:8080/api/employees/1
```

#### Using Postman

1. Open Postman
2. Import `postman_collection.json`
3. Select each request and click "Send"
4. Verify responses

### Step 8: Logs and Debugging

1. **View Application Logs**
   - Logs are displayed in console during execution
   - Log level configured in `application.properties`

2. **Enable Debug Mode**
   - Add to `application.properties`:
   ```properties
   logging.level.com.example.employeemanagement=DEBUG
   ```

3. **Monitor Database Queries**
   - Add to `application.properties`:
   ```properties
   logging.level.org.springframework.jdbc.core=DEBUG
   ```

### Step 9: GitHub Push

1. **Initialize Git Repository**
   ```bash
   git init
   git config user.name "Your Name"
   git config user.email "your.email@example.com"
   ```

2. **Add All Files**
   ```bash
   git add .
   ```

3. **Commit Changes**
   ```bash
   git commit -m "Employee Management CRUD using Spring Boot and Spring JDBC"
   ```

4. **Create GitHub Repository**
   - Go to https://github.com/new
   - Create new repository: `employee-management`
   - Do NOT initialize with README

5. **Push to GitHub**
   ```bash
   git branch -M main
   git remote add origin https://github.com/YOUR_USERNAME/employee-management.git
   git push -u origin main
   ```

## Project Configuration Files

### pom.xml
- Defines all Maven dependencies
- Spring Boot version: 2.7.14
- Java version: 1.8
- MySQL Connector: 8.0.33

### application.properties
- Database connection: `jdbc:mysql://localhost:3306/employee_db`
- Server port: 8080
- Logging configuration
- DevTools enabled for live reload

### schema.sql
- Database initialization script
- Employee table definition
- Sample data insertion

## File Structure

```
employee-management/
├── src/main/
│   ├── java/com/example/employeemanagement/
│   │   ├── EmployeeManagementApplication.java (Main class)
│   │   ├── controller/EmployeeController.java
│   │   ├── service/
│   │   │   ├── EmployeeService.java (Interface)
│   │   │   └── impl/EmployeeServiceImpl.java (Implementation)
│   │   ├── repository/
│   │   │   ├── EmployeeRepository.java (Interface)
│   │   │   └── impl/EmployeeRepositoryImpl.java (Implementation)
│   │   ├── model/Employee.java
│   │   ├── dto/
│   │   │   ├── EmployeeRequestDTO.java
│   │   │   └── EmployeeResponseDTO.java
│   │   ├── mapper/EmployeeRowMapper.java
│   │   ├── exception/
│   │   │   ├── ResourceNotFoundException.java
│   │   │   ├── ErrorResponse.java
│   │   │   └── GlobalExceptionHandler.java
│   │   └── config/
│   └── resources/
│       ├── application.properties
│       └── schema.sql
├── pom.xml
├── README.md
├── postman_collection.json
└── .gitignore
```

## Common Issues & Solutions

### Issue: MySQL Connection Failed
**Solution:**
1. Check MySQL is running: `mysql -u root -p`
2. Verify credentials in `application.properties`
3. Ensure database exists: `SHOW DATABASES;`

### Issue: Port 8080 Already in Use
**Solution:**
1. Change port in `application.properties`:
   ```properties
   server.port=8081
   ```
2. Or kill process on port 8080:
   ```bash
   # Windows
   netstat -ano | findstr :8080
   taskkill /PID <PID> /F
   ```

### Issue: Maven Build Fails
**Solution:**
```bash
# Clear Maven cache
mvn clean install -U -DskipTests
```

### Issue: Java Version Mismatch
**Solution:**
1. Verify Java version: `java -version`
2. Update JAVA_HOME environment variable
3. Update Maven compiler settings in pom.xml

### Issue: Validation Fails on POST Request
**Solution:**
1. Verify all required fields are provided
2. Check date format: YYYY-MM-DD
3. Check salary is positive number
4. Review error message in response

## Performance Optimization

1. **Connection Pooling** (if needed):
   ```properties
   spring.datasource.hikari.maximum-pool-size=20
   ```

2. **Query Optimization**:
   - Add database indexes on frequently queried columns
   - Use pagination for large result sets

3. **Caching** (future enhancement):
   - Add Spring Cache annotation
   - Configure Redis for distributed caching

## Security Considerations

1. **Database Credentials**:
   - Never commit credentials to public repositories
   - Use environment variables:
   ```bash
   set DB_USERNAME=root
   set DB_PASSWORD=root
   ```

2. **Input Validation**:
   - All inputs validated with JSR-303
   - SQL injection prevented by PreparedStatements

3. **Exception Handling**:
   - No sensitive information in error responses
   - All exceptions logged for debugging

## Next Steps

1. Add authentication/authorization (Spring Security)
2. Add pagination for employee list
3. Add search and filter functionality
4. Add audit logging
5. Deploy to cloud (AWS, Azure, GCP)
6. Add unit and integration tests

## Support & Resources

- Spring Boot Documentation: https://spring.io/projects/spring-boot
- Spring JDBC Documentation: https://spring.io/projects/spring-framework
- MySQL Documentation: https://dev.mysql.com/doc/
- Java 8 Documentation: https://docs.oracle.com/javase/8/

---

**Version**: 1.0.0  
**Last Updated**: May 30, 2025
