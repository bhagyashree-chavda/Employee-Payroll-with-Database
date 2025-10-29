package org.example.service;

import org.example.dao.EmployeeDao;
import org.example.dao.EmployeeDAOImpl;
import org.example.model.Employee;

import java.math.BigDecimal;
import java.util.List;

public class EmployeeService {
    private  final EmployeeDao employeeDao ;

     public  EmployeeService()
     {
         this.employeeDao = new EmployeeDAOImpl();
     }
      // add employee
    public  void addEmployee(String name, String position, BigDecimal salary) {
        if (salary.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Salary must be greater than zero!");
            return;
        }

        Employee employee = new Employee(name, position, salary);
        employeeDao.addEmployee(employee);
    }

    public void updateSalary(int id, double newSalary) {
        if (newSalary <= 0) {
            System.out.println("Invalid salary amount!");
            return;
        }

        employeeDao.updateSalary(id, newSalary);
    }

    // Delete employee
    public void deleteEmployee(int id) {
        employeeDao.deleteEmployee(id);
    }

    // List all employees
    public List<Employee> getAllEmployees() {
        return employeeDao.getAllEmployees();
    }
}


