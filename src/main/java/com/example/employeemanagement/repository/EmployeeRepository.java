package com.example.employeemanagement.repository;

import com.example.employeemanagement.model.Employee;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository {

    Long save(Employee employee);

    Optional<Employee> findById(Long id);

    List<Employee> findAll();

    boolean update(Long id, Employee employee);

    boolean delete(Long id);
}
