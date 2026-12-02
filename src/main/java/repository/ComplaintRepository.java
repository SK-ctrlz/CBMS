package repository;

import database.DatabaseConnection;
import model.Complaint;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ComplaintRepository {

    public boolean addComplaint(Complaint complaint) {
        String sql = "INSERT INTO complaints (user_id, department_id, category, subject, description, priority, status, created_date) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, complaint.getUserId());
                statement.setInt(2, complaint.getDepartmentId());
                statement.setString(3, complaint.getCategory());
                statement.setString(4, complaint.getSubject());
                statement.setString(5, complaint.getDescription());
                statement.setString(6, complaint.getPriority());
                statement.setString(7, complaint.getStatus());
                statement.setString(8, complaint.getCreatedDate());
                return statement.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            System.out.println("Error adding complaint: " + e.getMessage());
            return false;
        }
    }

    public List<Complaint> getAllComplaints() {
        List<Complaint> list = new ArrayList<>();
        String sql = "SELECT * FROM complaints ORDER BY complaint_id ASC";
        try (Connection connection = DatabaseConnection.connect();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching complaints: " + e.getMessage());
        }
        return list;
    }

    public List<Complaint> searchComplaints(String keyword, String statusFilter) {
        List<Complaint> list = new ArrayList<>();
        String sql = "SELECT * FROM complaints WHERE (LOWER(subject) LIKE ? OR LOWER(category) LIKE ? OR LOWER(description) LIKE ?)";
        boolean filterStatus = statusFilter != null && !statusFilter.equals("All");
        if (filterStatus) {
            sql += " AND status = ?";
        }
        sql += " ORDER BY complaint_id ASC";

        String like = "%" + (keyword == null ? "" : keyword.trim().toLowerCase()) + "%";

        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return list;
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, like);
                statement.setString(2, like);
                statement.setString(3, like);
                if (filterStatus) {
                    statement.setString(4, statusFilter);
                }
                try (ResultSet rs = statement.executeQuery()) {
                    while (rs.next()) {
                        list.add(mapRow(rs));
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error searching complaints: " + e.getMessage());
        }
        return list;
    }

    public boolean updateComplaint(Complaint complaint) {
        String updateComplaintSql = "UPDATE complaints SET user_id = ?, department_id = ?, category = ?, subject = ?, description = ?, priority = ?, status = ?, created_date = ? WHERE complaint_id = ?";
        String updateAssignSql = "UPDATE complaint_assignments SET status = ? WHERE complaint_id = ?";

        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            connection.setAutoCommit(false);

            try (PreparedStatement complaintStmt = connection.prepareStatement(updateComplaintSql);
                 PreparedStatement assignStmt = connection.prepareStatement(updateAssignSql)) {

                complaintStmt.setInt(1, complaint.getUserId());
                complaintStmt.setInt(2, complaint.getDepartmentId());
                complaintStmt.setString(3, complaint.getCategory());
                complaintStmt.setString(4, complaint.getSubject());
                complaintStmt.setString(5, complaint.getDescription());
                complaintStmt.setString(6, complaint.getPriority());
                complaintStmt.setString(7, complaint.getStatus());
                complaintStmt.setString(8, complaint.getCreatedDate());
                complaintStmt.setInt(9, complaint.getComplaintId());

                int rows = complaintStmt.executeUpdate();
                if (rows == 1) {
                    if (complaint.getStatus() != null && !complaint.getStatus().equalsIgnoreCase("Pending")) {
                        assignStmt.setString(1, complaint.getStatus());
                        assignStmt.setInt(2, complaint.getComplaintId());
                        assignStmt.executeUpdate();
                    }
                    connection.commit();
                    return true;
                }

                connection.rollback();
                return false;
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        } catch (SQLException e) {
            System.out.println("Error updating complaint: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteComplaint(int complaintId) {
        String sql = "DELETE FROM complaints WHERE complaint_id = ?";
        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, complaintId);
                return statement.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            System.out.println("Error deleting complaint: " + e.getMessage());
            return false;
        }
    }

    private Complaint mapRow(ResultSet rs) throws SQLException {
        return new Complaint(
                rs.getInt("complaint_id"),
                rs.getInt("user_id"),
                rs.getInt("department_id"),
                rs.getString("category"),
                rs.getString("subject"),
                rs.getString("description"),
                rs.getString("priority"),
                rs.getString("status"),
                rs.getString("created_date")
        );
    }
}