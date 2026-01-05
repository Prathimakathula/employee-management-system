package dao;

import java.sql.*;
import java.util.*;
import model.Employee;
import util.DBConnection;

public class EmployeeDAO {

    public void addEmployee(Employee e) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "INSERT INTO employee(name,email,department,salary) VALUES(?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, e.getName());
        ps.setString(2, e.getEmail());
        ps.setString(3, e.getDepartment());
        ps.setDouble(4, e.getSalary());
        ps.executeUpdate();
        con.close();
    }

    public List<Employee> getAllEmployees() throws Exception {
        List<Employee> list = new ArrayList<>();
        Connection con = DBConnection.getConnection();
        ResultSet rs = con.createStatement().executeQuery("SELECT * FROM employee");

        while(rs.next()){
            Employee e = new Employee();
            e.setId(rs.getInt("id"));
            e.setName(rs.getString("name"));
            e.setEmail(rs.getString("email"));
            e.setDepartment(rs.getString("department"));
            e.setSalary(rs.getDouble("salary"));
            list.add(e);
        }
        con.close();
        return list;
    }

public void updateEmployee(int id, String name, String email, String department, double salary) throws Exception {
    Connection con = DBConnection.getConnection();

    String sql = "UPDATE employee SET name=?, email=?, department=?, salary=? WHERE id=?";
    PreparedStatement ps = con.prepareStatement(sql);

    ps.setString(1, name);
    ps.setString(2, email);
    ps.setString(3, department);
    ps.setDouble(4, salary);
    ps.setInt(5, id);

    ps.executeUpdate();
    con.close();

}

public void deleteEmployee(int id) throws Exception {
    Connection con = DBConnection.getConnection();
    String sql = "DELETE FROM employee WHERE id=?";
    PreparedStatement ps = con.prepareStatement(sql);
    ps.setInt(1, id);
    ps.executeUpdate();
    con.close();
}
}


