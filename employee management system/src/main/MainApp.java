package main;

import java.util.*;
import dao.EmployeeDAO;
import model.Employee;

public class MainApp {

    public static void main(String[] args) throws Exception {

        try (Scanner sc = new Scanner(System.in)) {
        EmployeeDAO dao = new EmployeeDAO();

        while(true) {
            System.out.println("\n=== Employee Management System ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int ch = sc.nextInt();

            if(ch == 1) {
                Employee e = new Employee();
                System.out.print("Name: ");
                e.setName(sc.next());
                System.out.print("Email: ");
                e.setEmail(sc.next());
                System.out.print("Department: ");
                e.setDepartment(sc.next());
                System.out.print("Salary: ");
                e.setSalary(sc.nextDouble());
                dao.addEmployee(e);
                System.out.println("Employee Added Successfully");
            }

            else if(ch == 2) {
                dao.getAllEmployees().forEach(emp -> {
                    System.out.println(emp.getId()+"  "+emp.getName()+"  "+emp.getDepartment()+"  "+emp.getSalary());
                });
            }

            else if(ch == 3) {
    System.out.print("Enter Employee ID to Update: ");
    int id = sc.nextInt();
    sc.nextLine(); // clear buffer

    System.out.print("New Name: ");
    String name = sc.nextLine();

    System.out.print("New Email: ");
    String email = sc.nextLine();

    System.out.print("New Department: ");
    String dept = sc.nextLine();

    System.out.print("New Salary: ");
    double salary = sc.nextDouble();

    dao.updateEmployee(id, name, email, dept, salary);
    System.out.println("Employee Updated");
}

            else if(ch == 4) {
                System.out.print("Enter Employee ID to Delete: ");
                int id = sc.nextInt();
                dao.deleteEmployee(id);
                System.out.println("Employee Deleted");
            }

            else if(ch == 5) {
                System.out.println("Thank you!");
                break;
            }
        }
    }
    }
}
