package repository;

import database.DatabaseConnection;
import model.Staff;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StaffRepository {

    public boolean addStaff(Staff staff) {
        String sql = "INSERT INTO staff (name, phone, email, department_id, designation) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, staff.getName());
                statement.setString(2, staff.getPhone());
                statement.setString(3, staff.getEmail());
                statement.setInt(4, staff.getDepartmentId());
                statement.setString(5, staff.getDesignation());
                return statement.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            System.out.println("Error adding staff: " + e.getMessage());
            return false;
        }
    }

    public List<Staff> getAllStaff() {
        List<Staff> list = new ArrayList<>();
        String sql = "SELECT * FROM staff ORDER BY staff_id ASC";
        try (Connection connection = DatabaseConnection.connect();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Staff(
                        rs.getInt("staff_id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getInt("department_id"),
                        rs.getString("designation")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching staff: " + e.getMessage());
        }
        return list;
    }

    public boolean updateStaff(Staff staff) {
        String sql = "UPDATE staff SET name = ?, phone = ?, email = ?, department_id = ?, designation = ? WHERE staff_id = ?";
        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, staff.getName());
                statement.setString(2, staff.getPhone());
                statement.setString(3, staff.getEmail());
                statement.setInt(4, staff.getDepartmentId());
                statement.setString(5, staff.getDesignation());
                statement.setInt(6, staff.getStaffId());
                return statement.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            System.out.println("Error updating staff: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteStaff(int staffId) {
        String sql = "DELETE FROM staff WHERE staff_id = ?";
        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, staffId);
                return statement.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            System.out.println("Error deleting staff: " + e.getMessage());
            return false;
        }
    }
}
