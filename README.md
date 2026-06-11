# Employee Management System

A complete REST API-based Employee Management Application built with Spring Boot, Spring JDBC, and MySQL.

## Project Overview

This application provides a comprehensive CRUD (Create, Read, Update, Delete) system for managing employee information. It follows clean code principles and uses a layered architecture pattern for better maintainability and scalability.

## Features

- **Create Employee**: Register a new employee with validation
- **Read Employee**: Retrieve employee details by ID or fetch all employees
- **Update Employee**: Modify existing employee information
- **Delete Employee**: Remove employee records
- **Input Validation**: Using JSR-303 annotations (@NotBlank, @NotNull, @Positive)
- **Exception Handling**: Global exception handler with meaningful error messages
- **Logging**: Comprehensive logging using SLF4J
- **DTO Pattern**: Clean separation between API contracts and internal models
- **Spring JDBC**: Direct database access without ORM overhead

## Technology Stack

- **Language**: Java 8
- **Framework**: Spring Boot 2.7.14
- **Database**: MySQL 8.0
- **Build Tool**: Maven 3.6+
- **JDBC**: Spring JDBC (JdbcTemplate)
- **Validation**: Spring Boot Validation
- **Logging**: SLF4J with Logback

## Database Setup

### Prerequisites

- MySQL Server installed and running
- MySQL client or MySQL Workbench

### Create Database and Table

1. **Open MySQL Command Line or MySQL Workbench**

2. **Run the following SQL commands**:

```sql
-- Create Database
CREATE DATABASE IF NOT EXISTS employee_db;

-- Use Database
USE employee_db;

-- Create Table
CREATE TABLE IF NOT EXISTS employee (
    employee_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    address VARCHAR(255),
    salary DOUBLE NOT NULL,
    joining_date DATE NOT NULL
);

-- Insert Sample Data
INSERT INTO employee (first_name, last_name, address, salary, joining_date) VALUES
('John', 'Doe', 'Hyderabad', 50000.0, '2025-01-15'),
('Jane', 'Smith', 'Bangalore', 60000.0, '2025-02-20'),
('Robert', 'Johnson', 'Chennai', 55000.0, '2025-03-10');
```

3. **Verify the database**:

```sql
SELECT * FROM employee;
```

## Project Structure

```
employee-management/
├── src/
│   ├── main/
│   │   ├── java/com/example/employeemanagement/
│   │   │   ├── controller/
│   │   │   │   └── EmployeeController.java
│   │   │   ├── service/
│   │   │   │   ├── EmployeeService.java
│   │   │   │   └── impl/
│   │   │   │       └── EmployeeServiceImpl.java
│   │   │   ├── repository/
│   │   │   │   ├── EmployeeRepository.java
│   │   │   │   └── impl/
│   │   │   │       └── EmployeeRepositoryImpl.java
│   │   │   ├── model/
│   │   │   │   └── Employee.java
│   │   │   ├── dto/
│   │   │   │   ├── EmployeeRequestDTO.java
│   │   │   │   └── EmployeeResponseDTO.java
│   │   │   ├── mapper/
│   │   │   │   └── EmployeeRowMapper.java
│   │   │   ├── exception/
│   │   │   │   ├── ResourceNotFoundException.java
│   │   │   │   ├── ErrorResponse.java
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   └── EmployeeManagementApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── schema.sql
│   └── test/
└── pom.xml
```

## Maven Commands

### Build the Project

```bash
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

### Run Tests

```bash
mvn test
```

### Clean Build

```bash
mvn clean
```

### Package as JAR

```bash
mvn clean package
```

### Run JAR File

```bash
java -jar target/employee-management-1.0.0.jar
```

## Run Instructions

### Step 1: Clone the Repository

```bash
git clone <repository-url>
cd employee-management
```

### Step 2: Configure Database

Update `src/main/resources/application.properties` with your MySQL credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=root
spring.datasource.password=root
```

### Step 3: Build the Project

```bash
mvn clean install
```

### Step 4: Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### Step 5: Test the APIs

Use Postman or cURL to test the REST APIs (see API Endpoints section below).

## API Endpoints

### Base URL

```
http://localhost:8080/api/employees
```

### 1. Create Employee

**Method**: POST  
**Endpoint**: `/api/employees`  
**Status Code**: 201 CREATED

**Request Body**:

```json
{
  "firstName": "John",
  "lastName": "Doe",
  "address": "Hyderabad",
  "salary": 50000,
  "joiningDate": "2025-01-15"
}
```

**Response**:

```json
{
  "employeeId": 4,
  "firstName": "John",
  "lastName": "Doe",
  "address": "Hyderabad",
  "salary": 50000.0,
  "joiningDate": "2025-01-15"
}
```

### 2. Get Employee By ID

**Method**: GET  
**Endpoint**: `/api/employees/{id}`  
**Status Code**: 200 OK

**Example**: `/api/employees/1`

**Response**:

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

### 3. Get All Employees

**Method**: GET  
**Endpoint**: `/api/employees`  
**Status Code**: 200 OK

**Response**:

```json
[
  {
    "employeeId": 1,
    "firstName": "John",
    "lastName": "Doe",
    "address": "Hyderabad",
    "salary": 50000.0,
    "joiningDate": "2025-01-15"
  },
  {
    "employeeId": 2,
    "firstName": "Jane",
    "lastName": "Smith",
    "address": "Bangalore",
    "salary": 60000.0,
    "joiningDate": "2025-02-20"
  }
]
```

### 4. Update Employee

**Method**: PUT  
**Endpoint**: `/api/employees/{id}`  
**Status Code**: 200 OK

**Example**: `/api/employees/1`

**Request Body**:

```json
{
  "firstName": "John Updated",
  "lastName": "Doe",
  "address": "Bangalore",
  "salary": 70000,
  "joiningDate": "2025-01-15"
}
```

**Response**:

```json
{
  "employeeId": 1,
  "firstName": "John Updated",
  "lastName": "Doe",
  "address": "Bangalore",
  "salary": 70000.0,
  "joiningDate": "2025-01-15"
}
```

### 5. Delete Employee

**Method**: DELETE  
**Endpoint**: `/api/employees/{id}`  
**Status Code**: 200 OK

**Example**: `/api/employees/1`

**Response**:

```json
{
  "message": "Employee deleted successfully"
}
```

## Error Handling

### Example: Employee Not Found (404)

```json
{
  "timestamp": "2025-05-30T10:30:45.123456",
  "status": 404,
  "error": "Resource Not Found",
  "message": "Employee not found with ID: 999",
  "path": "/api/employees/999"
}
```

### Example: Validation Error (400)

```json
{
  "timestamp": "2025-05-30T10:31:20.654321",
  "status": 400,
  "error": "Validation Failed",
  "errors": {
    "firstName": "First name is required",
    "salary": "Salary must be positive"
  },
  "path": "/api/employees"
}
```

## Sample Requests with cURL

### Create Employee

```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Alex",
    "lastName": "Brown",
    "address": "Pune",
    "salary": 65000,
    "joiningDate": "2025-04-10"
  }'
```

### Get All Employees

```bash
curl -X GET http://localhost:8080/api/employees
```

### Get Employee By ID

```bash
curl -X GET http://localhost:8080/api/employees/1
```

### Update Employee

```bash
curl -X PUT http://localhost:8080/api/employees/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Alex Updated",
    "lastName": "Brown",
    "address": "Mumbai",
    "salary": 75000,
    "joiningDate": "2025-04-10"
  }'
```

### Delete Employee

```bash
curl -X DELETE http://localhost:8080/api/employees/1
```

## Postman Collection

A complete Postman collection is included in the `postman_collection.json` file.

### Import into Postman

1. Open Postman
2. Click **Import**
3. Select the `postman_collection.json` file
4. All endpoints will be available in the collection

## Validation Rules

- **First Name**: Required, non-blank
- **Last Name**: Required, non-blank
- **Address**: Required, non-blank
- **Salary**: Required, must be positive
- **Joining Date**: Required, valid date format (YYYY-MM-DD)

## Logging

The application uses SLF4J with Logback for logging. Logs are configured in the console output with the following format:

```
2025-05-30 10:30:45 - [Employee registered successfully with ID: 4]
2025-05-30 10:30:50 - [Employee retrieved successfully with ID: 4]
```

## GitHub Push Steps

### Initialize Git Repository

```bash
git init
```

### Add All Files

```bash
git add .
```

### Commit Changes

```bash
git commit -m "Employee Management CRUD using Spring Boot and Spring JDBC"
```

### Rename Branch to Main

```bash
git branch -M main
```

### Add Remote Repository

```bash
git remote add origin <your-github-repository-url>
```

### Push to GitHub

```bash
git push -u origin main
```

## Architecture Overview

The application follows a **Layered Architecture** pattern:

1. **Controller Layer**: Handles HTTP requests and responses
2. **Service Layer**: Contains business logic and orchestration
3. **Repository Layer**: Manages database operations using JDBC
4. **Model/DTO Layer**: Defines data structures
5. **Exception Layer**: Handles custom exceptions and error responses
6. **Mapper Layer**: Converts database rows to objects

## Key Features

- **Manual Constructors, Getters, and Setters**: All implemented manually without Lombok
- **Spring JDBC**: Direct database access with JdbcTemplate
- **No ORM**: Does not use Hibernate or Spring Data JPA
- **Clean Code**: Following SOLID principles and design patterns
- **Reusable Components**: RowMapper, DTOs, and utility classes
- **Comprehensive Logging**: SLF4J for debugging and monitoring
- **Validation**: Input validation at the controller level
- **Exception Handling**: Global exception handler for consistent error responses

## Troubleshooting

### Connection Error

If you get a connection error:

1. Verify MySQL is running
2. Check database URL in `application.properties`
3. Verify database credentials
4. Ensure database `employee_db` exists

### Port Already in Use

If port 8080 is already in use, change it in `application.properties`:

```properties
server.port=8081
```

### Build Issues

```bash
# Clean Maven cache
mvn clean install -DskipTests
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make changes and commit
4. Push to branch
5. Submit a pull request

## License

This project is open source and available under the MIT License.

## Support

For issues or questions, please open an issue on GitHub or contact the development team.

---

**Created by**: Senior Java Backend Developer  
**Date**: May 30, 2025  
**Version**: 1.0.0
