package org.example.dao;
import org.example.model.Employee;
import org.example.util.DBUtils;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

public class EmployeeDAOImpl implements  EmployeeDao {
    @Override
    public  void addEmployee(Employee employee)
    {
        String sql = "INSERT INTO employees (name , position ,salary ) VALUES ( ? , ? , ? )";
        try(Connection conn = DBUtils.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql))
        {
            ps.setString(1,employee.getName());
            ps.setString(2, employee.getPosition());
            ps.setBigDecimal(3,employee.getSalary());
            ps.executeUpdate();
            System.out.println("Employee added successfully");

        } catch (SQLException e) {
            System.err.println(" Error adding employee: " + e.getMessage());
        }
    }

    @Override
    public void updateSalary(int id, double newSalary) {
        String sql = "UPDATE employees SET salary = ? WHERE id = ?" ;

        try(Connection conn = DBUtils.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql))
        {

            ps.setBigDecimal(1, new BigDecimal(newSalary));
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("alary updated for employee ID " + id);
            } else {
                System.out.println("Employee ID not found.");
            }

        }
        catch (SQLException e )
        {
            System.err.println(" Error updating salary: " + e.getMessage());
        }

    }

    @Override
    public void deleteEmployee(int id) {

        String sql = "DELETE FROM employees WHERE id = ?";
        try(Connection conn = DBUtils.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql))
        {
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Salary updated successfully for employee ID \" + id");
            } else {
                System.out.println("Employee ID not found.");
            }
        } catch (SQLException e) {
            System.err.println(" Error deleting employee: " + e.getMessage());
        }

    }

    @Override
    public List<Employee> getAllEmployees()
    {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employees ORDER BY id";

        try (Connection conn = DBUtils.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Employee emp = new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("position"),
                        rs.getBigDecimal("salary")
                );
                employees.add(emp);
            }

        } catch (SQLException e) {
            System.err.println("Error fetching employees: " + e.getMessage());
        }

        return employees;
    }
    }


