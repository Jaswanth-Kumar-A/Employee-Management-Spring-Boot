package com.example.employeemanagement.repository.impl;

import com.example.employeemanagement.mapper.EmployeeRowMapper;
import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeRepositoryImpl.class);

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private static final String INSERT_SQL = "INSERT INTO employee (first_name, last_name, address, salary, joining_date) VALUES (?, ?, ?, ?, ?)";
    private static final String SELECT_BY_ID_SQL = "SELECT * FROM employee WHERE employee_id = ?";
    private static final String SELECT_ALL_SQL = "SELECT * FROM employee";
    private static final String UPDATE_SQL = "UPDATE employee SET first_name = ?, last_name = ?, address = ?, salary = ?, joining_date = ? WHERE employee_id = ?";
    private static final String DELETE_SQL = "DELETE FROM employee WHERE employee_id = ?";
    private static final String COUNT_SQL = "SELECT COUNT(*) FROM employee WHERE employee_id = ?";

    @Override
    public Long save(Employee employee) {
        logger.debug("Saving employee: {}", employee);

        KeyHolder keyHolder = new GeneratedKeyHolder();

        PreparedStatementCreator creator = new PreparedStatementCreator() {
            @Override
            public PreparedStatement createPreparedStatement(Connection con) throws java.sql.SQLException {
                PreparedStatement ps = con.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, employee.getFirstName());
                ps.setString(2, employee.getLastName());
                ps.setString(3, employee.getAddress());
                ps.setDouble(4, employee.getSalary());
                ps.setDate(5, Date.valueOf(employee.getJoiningDate()));
                return ps;
            }
        };

        jdbcTemplate.update(creator, keyHolder);
        Long employeeId = keyHolder.getKey().longValue();
        logger.info("Employee saved successfully with ID: {}", employeeId);
        return employeeId;
    }

    @Override
    public Optional<Employee> findById(Long id) {
        logger.debug("Finding employee by ID: {}", id);

        try {
            Employee employee = jdbcTemplate.queryForObject(
                    SELECT_BY_ID_SQL,
                    new Object[]{id},
                    new EmployeeRowMapper()
            );
            logger.info("Employee found with ID: {}", id);
            return Optional.of(employee);
        } catch (Exception e) {
            logger.warn("Employee not found with ID: {}", id);
            return Optional.empty();
        }
    }

    @Override
    public List<Employee> findAll() {
        logger.debug("Fetching all employees");

        List<Employee> employees = jdbcTemplate.query(
                SELECT_ALL_SQL,
                new EmployeeRowMapper()
        );
        logger.info("Total employees fetched: {}", employees.size());
        return employees;
    }

    @Override
    public boolean update(Long id, Employee employee) {
        logger.debug("Updating employee with ID: {} and data: {}", id, employee);

        int rowsAffected = jdbcTemplate.update(
                UPDATE_SQL,
                employee.getFirstName(),
                employee.getLastName(),
                employee.getAddress(),
                employee.getSalary(),
                Date.valueOf(employee.getJoiningDate()),
                id
        );

        if (rowsAffected > 0) {
            logger.info("Employee updated successfully with ID: {}", id);
            return true;
        } else {
            logger.warn("No employee found to update with ID: {}", id);
            return false;
        }
    }

    @Override
    public boolean delete(Long id) {
        logger.debug("Deleting employee with ID: {}", id);

        int rowsAffected = jdbcTemplate.update(DELETE_SQL, id);

        if (rowsAffected > 0) {
            logger.info("Employee deleted successfully with ID: {}", id);
            return true;
        } else {
            logger.warn("No employee found to delete with ID: {}", id);
            return false;
        }
    }
}
