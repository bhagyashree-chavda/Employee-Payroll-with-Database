package org.example.app;

import org.example.model.Employee;
import org.example.service.EmployeeService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        System.out.println(".....EMPLOYEE PAYROLL MANAGEMENT ....");
        while (running) {
            System.out.println("\n choose an option : ");
            System.out.println("1 . Add Employee");
            System.out.println("2. Update salary ");
            System.out.println("3. Delete Employee ");
            System.out.println("4 . view all Employees");
            System.out.println("5 . Exit .");
            System.out.println("Enter your choice : ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter position: ");
                    String position = scanner.nextLine();

                    System.out.print("Enter salary: ");
                    BigDecimal salary = new BigDecimal(scanner.nextLine());

                    service.addEmployee(name, position, salary);

                }
                case 2 -> {
                    System.out.print("Enter employee ID to update: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter new salary: ");
                    double newSalary = scanner.nextDouble();

                    service.updateSalary(id, newSalary);
                }
                case 3 -> {
                    System.out.print("Enter employee ID to delete: ");
                    int id = scanner.nextInt();

                    service.deleteEmployee(id);

                }
                case 4 -> {
                    List<Employee> employees = service.getAllEmployees();
                    System.out.println("\n Employee List:");
                    for (Employee emp : employees) {
                        System.out.println(emp);
                    }
                }
                    case 5 -> {
                        System.out.println(" Exiting... Goodbye!");
                        running = false;
                    }
                    default -> System.out.println("Invalid choice... please try again !");
                }

            }
            scanner.close();
        }

    }