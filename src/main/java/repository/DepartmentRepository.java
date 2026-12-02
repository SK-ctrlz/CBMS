package repository;

import database.DatabaseConnection;
import model.Department;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartmentRepository {

    public boolean addDepartment(Department department) {
        String sql = "INSERT INTO departments (department_name, head_name, contact_email, description) VALUES (?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, department.getDepartmentName());
                statement.setString(2, department.getHeadName());
                statement.setString(3, department.getContactEmail());
                statement.setString(4, department.getDescription());
                return statement.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            System.out.println("Error adding department: " + e.getMessage());
            return false;
        }
    }

    public List<Department> getAllDepartments() {
        List<Department> list = new ArrayList<>();
        String sql = "SELECT * FROM departments ORDER BY department_id ASC";
        try (Connection connection = DatabaseConnection.connect();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Department(
                        rs.getInt("department_id"),
                        rs.getString("department_name"),
                        rs.getString("head_name"),
                        rs.getString("contact_email"),
                        rs.getString("description")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching departments: " + e.getMessage());
        }
        return list;
    }

    public boolean updateDepartment(Department department) {
        String sql = "UPDATE departments SET department_name = ?, head_name = ?, contact_email = ?, description = ? WHERE department_id = ?";
        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, department.getDepartmentName());
                statement.setString(2, department.getHeadName());
                statement.setString(3, department.getContactEmail());
                statement.setString(4, department.getDescription());
                statement.setInt(5, department.getDepartmentId());
                return statement.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            System.out.println("Error updating department: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteDepartment(int departmentId) {
        String sql = "DELETE FROM departments WHERE department_id = ?";
        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, departmentId);
                return statement.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            System.out.println("Error deleting department: " + e.getMessage());
            return false;
        }
    }
}
