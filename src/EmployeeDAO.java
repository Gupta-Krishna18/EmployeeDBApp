import java.sql.*;
import java.util.*;

public class EmployeeDAO {
    Connection conn = DBConnection.getConnection();

    public void addEmployee(Employee emp) throws SQLException {
        String query = "INSERT INTO employees (name, department, salary) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, emp.getName());
        ps.setString(2, emp.getDepartment());
        ps.setDouble(3, emp.getSalary());
        ps.executeUpdate();
        System.out.println("Employee Added Successfully!");
    }

    public void viewEmployees() throws SQLException {
        String query = "SELECT * FROM employees";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(query);
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " +
                    rs.getString("department") + " | " + rs.getDouble("salary"));
        }
    }

    public void updateEmployee(int id, double newSalary) throws SQLException {
        String query = "UPDATE employees SET salary=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setDouble(1, newSalary);
        ps.setInt(2, id);
        ps.executeUpdate();
        System.out.println("Employee Updated Successfully!");
    }

    public void deleteEmployee(int id) throws SQLException {
        String query = "DELETE FROM employees WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setInt(1, id);
        ps.executeUpdate();
        System.out.println("Employee Deleted Successfully!");
    }
}
