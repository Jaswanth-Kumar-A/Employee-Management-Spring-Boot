package com.example.employeemanagement.controller;

import com.example.employeemanagement.dto.EmployeeRequestDTO;
import com.example.employeemanagement.dto.EmployeeResponseDTO;
import com.example.employeemanagement.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);

    @Autowired
    private EmployeeService employeeService;

    /**
     * Create a new employee POST /api/employees
     */
    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> createEmployee(@Valid @RequestBody EmployeeRequestDTO requestDTO) {
        logger.info("Creating new employee: {}", requestDTO.getFirstName());

        EmployeeResponseDTO responseDTO = employeeService.registerEmployee(requestDTO);

        logger.info("Employee created successfully with ID: {}", responseDTO.getEmployeeId());
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    /**
     * Get employee by ID GET /api/employees/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(@PathVariable Long id) {
        logger.info("Fetching employee with ID: {}", id);

        EmployeeResponseDTO responseDTO = employeeService.getEmployeeById(id);

        logger.info("Employee retrieved successfully with ID: {}", id);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    /**
     * Get all employees GET /api/employees
     */
    @GetMapping
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployees() {
        logger.info("Fetching all employees");

        List<EmployeeResponseDTO> employees = employeeService.getAllEmployees();

        logger.info("Total employees retrieved: {}", employees.size());
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }

    /**
     * Update employee PUT /api/employees/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequestDTO requestDTO) {
        logger.info("Updating employee with ID: {}", id);

        EmployeeResponseDTO responseDTO = employeeService.updateEmployee(id, requestDTO);

        logger.info("Employee updated successfully with ID: {}", id);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    /**
     * Delete employee DELETE /api/employees/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteEmployee(@PathVariable Long id) {
        logger.info("Deleting employee with ID: {}", id);

        employeeService.deleteEmployee(id);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Employee deleted successfully");

        logger.info("Employee deleted successfully with ID: {}", id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
