-- ============================================================
-- Employee Management System - Database Initialization Script
-- ============================================================
-- Database: employee_db
-- Tables: employee
-- Created: May 30, 2025
-- ============================================================

-- Step 1: Create Database
-- ============================================================
CREATE DATABASE IF NOT EXISTS employee_db;

-- Step 2: Use Database
-- ============================================================
USE employee_db;

-- Step 3: Create Employee Table
-- ============================================================
CREATE TABLE IF NOT EXISTS employee (
    employee_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    address VARCHAR(255),
    salary DOUBLE NOT NULL,
    joining_date DATE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Step 4: Verify Table Creation
-- ============================================================
SHOW TABLES;
DESC employee;

-- Step 5: Insert Sample Data
-- ============================================================
INSERT INTO employee (first_name, last_name, address, salary, joining_date) VALUES
('Aarav', 'Sharma', 'Hyderabad', 50000.0, '2025-01-15'),
('Diya', 'Reddy', 'Bengaluru', 60000.0, '2025-02-20'),
('Vikram', 'Iyer', 'Chennai', 55000.0, '2025-03-10');

-- Step 6: Verify Data
-- ============================================================
SELECT * FROM employee;
SELECT COUNT(*) as total_employees FROM employee;

-- Step 7: Useful Queries
-- ============================================================
-- Get employee by ID
-- SELECT * FROM employee WHERE employee_id = 1;

-- Get employee by name
-- SELECT * FROM employee WHERE first_name LIKE 'Aarav%';

-- Get employees with salary above 50000
-- SELECT * FROM employee WHERE salary > 50000;

-- Update employee
-- UPDATE employee SET salary = 75000 WHERE employee_id = 1;

-- Delete employee
-- DELETE FROM employee WHERE employee_id = 1;

-- Get total salary
-- SELECT SUM(salary) as total_salary FROM employee;

-- Get average salary
-- SELECT AVG(salary) as average_salary FROM employee;

-- Get employees sorted by salary (descending)
-- SELECT * FROM employee ORDER BY salary DESC;

-- ============================================================
-- Database Initialization Complete!
-- ============================================================
-- 
-- To run this script:
-- 1. Save this file as "init_database.sql"
-- 2. Run: mysql -u root -p < init_database.sql
-- 3. Or copy-paste in MySQL Workbench or command line
--
-- Database is ready for Employee Management Application!
-- ============================================================
