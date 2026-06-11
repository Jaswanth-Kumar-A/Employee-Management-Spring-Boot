package com.example.employeemanagement.service.impl;

import com.example.employeemanagement.dto.EmployeeRequestDTO;
import com.example.employeemanagement.dto.EmployeeResponseDTO;
import com.example.employeemanagement.exception.ResourceNotFoundException;
import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;
import com.example.employeemanagement.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeServiceImpl.class);

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public EmployeeResponseDTO registerEmployee(EmployeeRequestDTO dto) {
        logger.info("Registering new employee: {}", dto.getFirstName());

        // Create Employee object from DTO
        Employee employee = new Employee(
                dto.getFirstName(),
                dto.getLastName(),
                dto.getAddress(),
                dto.getSalary(),
                dto.getJoiningDate()
        );

        // Save to database
        Long employeeId = employeeRepository.save(employee);

        logger.info("Employee registered successfully with ID: {}", employeeId);

        // Return response DTO
        return new EmployeeResponseDTO(
                employeeId,
                employee.getFirstName(),
                employee.getLastName(),
                employee.getAddress(),
                employee.getSalary(),
                employee.getJoiningDate()
        );
    }

    @Override
    public EmployeeResponseDTO getEmployeeById(Long id) {
        logger.info("Fetching employee with ID: {}", id);

        Optional<Employee> employee = employeeRepository.findById(id);

        if (!employee.isPresent()) {
            logger.error("Employee not found with ID: {}", id);
            throw new ResourceNotFoundException("Employee not found with ID: " + id);
        }

        Employee emp = employee.get();
        logger.info("Employee found with ID: {}", id);

        return new EmployeeResponseDTO(
                emp.getEmployeeId(),
                emp.getFirstName(),
                emp.getLastName(),
                emp.getAddress(),
                emp.getSalary(),
                emp.getJoiningDate()
        );
    }

    @Override
    public List<EmployeeResponseDTO> getAllEmployees() {
        logger.info("Fetching all employees");

        List<Employee> employees = employeeRepository.findAll();
        List<EmployeeResponseDTO> responseDTOs = new ArrayList<>();

        for (Employee employee : employees) {
            EmployeeResponseDTO dto = new EmployeeResponseDTO(
                    employee.getEmployeeId(),
                    employee.getFirstName(),
                    employee.getLastName(),
                    employee.getAddress(),
                    employee.getSalary(),
                    employee.getJoiningDate()
            );
            responseDTOs.add(dto);
        }

        logger.info("Total employees fetched: {}", responseDTOs.size());
        return responseDTOs;
    }

    @Override
    public EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO dto) {
        logger.info("Updating employee with ID: {}", id);

        // Check if employee exists
        Optional<Employee> employee = employeeRepository.findById(id);

        if (!employee.isPresent()) {
            logger.error("Employee not found with ID: {}", id);
            throw new ResourceNotFoundException("Employee not found with ID: " + id);
        }

        // Create Employee object from DTO
        Employee updatedEmployee = new Employee(
                dto.getFirstName(),
                dto.getLastName(),
                dto.getAddress(),
                dto.getSalary(),
                dto.getJoiningDate()
        );

        // Update employee
        boolean isUpdated = employeeRepository.update(id, updatedEmployee);

        if (!isUpdated) {
            logger.error("Failed to update employee with ID: {}", id);
            throw new RuntimeException("Failed to update employee with ID: " + id);
        }

        logger.info("Employee updated successfully with ID: {}", id);

        return new EmployeeResponseDTO(
                id,
                updatedEmployee.getFirstName(),
                updatedEmployee.getLastName(),
                updatedEmployee.getAddress(),
                updatedEmployee.getSalary(),
                updatedEmployee.getJoiningDate()
        );
    }

    @Override
    public void deleteEmployee(Long id) {
        logger.info("Deleting employee with ID: {}", id);

        // Check if employee exists
        Optional<Employee> employee = employeeRepository.findById(id);

        if (!employee.isPresent()) {
            logger.error("Employee not found with ID: {}", id);
            throw new ResourceNotFoundException("Employee not found with ID: " + id);
        }

        // Delete employee
        boolean isDeleted = employeeRepository.delete(id);

        if (!isDeleted) {
            logger.error("Failed to delete employee with ID: {}", id);
            throw new RuntimeException("Failed to delete employee with ID: " + id);
        }

        logger.info("Employee deleted successfully with ID: {}", id);
    }
}
