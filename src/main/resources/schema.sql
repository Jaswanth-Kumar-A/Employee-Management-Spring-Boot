-- Create Employee Database
CREATE DATABASE IF NOT EXISTS employee_db;
USE employee_db;

-- Create Employee Table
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
('Aarav', 'Sharma', 'Hyderabad', 50000.0, '2025-01-15'),
('Diya', 'Reddy', 'Bengaluru', 60000.0, '2025-02-20'),
('Vikram', 'Iyer', 'Chennai', 55000.0, '2025-03-10');
