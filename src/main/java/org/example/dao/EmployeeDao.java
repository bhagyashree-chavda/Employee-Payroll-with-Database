package org.example.dao;

import org.example.model.Employee;

import java.util.List;

public interface EmployeeDao{

    // Add a new employee to the database
    void addEmployee(Employee employee);

    // Update salary of an existing employee
    void updateSalary(int id, double newSalary);

    // Delete an employee by ID
    void deleteEmployee(int id);

    // Get all employees from the database
    List<Employee> getAllEmployees();
}
