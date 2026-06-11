package com.example.employeemanagement.mapper;

import com.example.employeemanagement.model.Employee;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class EmployeeRowMapper implements RowMapper<Employee> {

    @Override
    public Employee mapRow(ResultSet resultSet, int rowNum) throws SQLException {
        Employee employee = new Employee();

        employee.setEmployeeId(resultSet.getLong("employee_id"));
        employee.setFirstName(resultSet.getString("first_name"));
        employee.setLastName(resultSet.getString("last_name"));
        employee.setAddress(resultSet.getString("address"));
        employee.setSalary(resultSet.getDouble("salary"));

        // Convert java.sql.Date to java.time.LocalDate
        java.sql.Date sqlDate = resultSet.getDate("joining_date");
        if (sqlDate != null) {
            employee.setJoiningDate(sqlDate.toLocalDate());
        }

        return employee;
    }
}
