# Employee Management System

**Description:**  
A console-based Java application to manage employee records with MySQL. Supports full CRUD operations: Add, View, Update, and Delete employees.  

**Technologies:**  
- Java, JDBC, MySQL  
- DAO architecture for database operations  

**Features:**  
- Add new employees (Name, Email, Department, Salary)  
- View all employees  
- Update employee details  
- Delete employee by ID  

**Setup:**  
1. Create MySQL database and table:

```sql
CREATE DATABASE ems;
USE ems;
CREATE TABLE employee (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100),
    department VARCHAR(100),
    salary DOUBLE
);

Configure database connection in DBConnection.java

Compile and run:javac -cp ".;lib/*" src\util\DBConnection.java src\model\Employee.java src\dao\EmployeeDAO.java src\main\MainApp.java
java -cp ".;lib/*;src" main.MainApp

Outcome:
Manage employee records easily through a Java console application connected to MySQL.