package com.example.employeemanagement.model;

import java.time.LocalDate;

public class Employee {

    private Long employeeId;
    private String firstName;
    private String lastName;
    private String address;
    private Double salary;
    private LocalDate joiningDate;

    // No Argument Constructor
    public Employee() {
    }

    // Parameterized Constructor
    public Employee(Long employeeId, String firstName, String lastName, String address, Double salary, LocalDate joiningDate) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.salary = salary;
        this.joiningDate = joiningDate;
    }

    // Constructor without employeeId (for insert operations)
    public Employee(String firstName, String lastName, String address, Double salary, LocalDate joiningDate) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.salary = salary;
        this.joiningDate = joiningDate;
    }

    // Getters
    public Long getEmployeeId() {
        return employeeId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getAddress() {
        return address;
    }

    public Double getSalary() {
        return salary;
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    // Setters
    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }

    // toString Method
    @Override
    public String toString() {
        return "Employee{"
                + "employeeId=" + employeeId
                + ", firstName='" + firstName + '\''
                + ", lastName='" + lastName + '\''
                + ", address='" + address + '\''
                + ", salary=" + salary
                + ", joiningDate=" + joiningDate
                + '}';
    }
}
