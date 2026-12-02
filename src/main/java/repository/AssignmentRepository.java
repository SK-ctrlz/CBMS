package repository;

import database.DatabaseConnection;
import model.Assignment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AssignmentRepository {

    public boolean addAssignment(Assignment assignment) {
        String insertSql = "INSERT INTO complaint_assignments (complaint_id, staff_id, assigned_date, remarks, status) VALUES (?, ?, ?, ?, ?)";
        String updateComplaintSql = "UPDATE complaints SET status = ? WHERE complaint_id = ?";

        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            connection.setAutoCommit(false);

            try (PreparedStatement insertStmt = connection.prepareStatement(insertSql);
                 PreparedStatement updateStmt = connection.prepareStatement(updateComplaintSql)) {

                insertStmt.setInt(1, assignment.getComplaintId());
                insertStmt.setInt(2, assignment.getStaffId());
                insertStmt.setString(3, assignment.getAssignedDate());
                insertStmt.setString(4, assignment.getRemarks());
                insertStmt.setString(5, assignment.getStatus());

                int rows = insertStmt.executeUpdate();
                if (rows == 1) {
                    updateStmt.setString(1, assignment.getStatus());
                    updateStmt.setInt(2, assignment.getComplaintId());
                    updateStmt.executeUpdate();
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
            System.out.println("Error adding assignment: " + e.getMessage());
            return false;
        }
    }

    public List<Assignment> getAllAssignments() {
        List<Assignment> list = new ArrayList<>();
        String sql = "SELECT * FROM complaint_assignments ORDER BY assignment_id ASC";
        try (Connection connection = DatabaseConnection.connect();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Assignment(
                        rs.getInt("assignment_id"),
                        rs.getInt("complaint_id"),
                        rs.getInt("staff_id"),
                        rs.getString("assigned_date"),
                        rs.getString("remarks"),
                        rs.getString("status")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching assignments: " + e.getMessage());
        }
        return list;
    }

    public boolean updateAssignment(Assignment assignment) {
        String updateAssignSql = "UPDATE complaint_assignments SET complaint_id = ?, staff_id = ?, assigned_date = ?, remarks = ?, status = ? WHERE assignment_id = ?";
        String updateComplaintSql = "UPDATE complaints SET status = ? WHERE complaint_id = ?";

        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            connection.setAutoCommit(false);

            try (PreparedStatement assignStmt = connection.prepareStatement(updateAssignSql);
                 PreparedStatement complaintStmt = connection.prepareStatement(updateComplaintSql)) {

                assignStmt.setInt(1, assignment.getComplaintId());
                assignStmt.setInt(2, assignment.getStaffId());
                assignStmt.setString(3, assignment.getAssignedDate());
                assignStmt.setString(4, assignment.getRemarks());
                assignStmt.setString(5, assignment.getStatus());
                assignStmt.setInt(6, assignment.getAssignmentId());

                int rows = assignStmt.executeUpdate();
                if (rows == 1) {
                    complaintStmt.setString(1, assignment.getStatus());
                    complaintStmt.setInt(2, assignment.getComplaintId());
                    complaintStmt.executeUpdate();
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
            System.out.println("Error updating assignment: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteAssignment(int assignmentId) {
        String sql = "DELETE FROM complaint_assignments WHERE assignment_id = ?";
        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, assignmentId);
                return statement.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            System.out.println("Error deleting assignment: " + e.getMessage());
            return false;
        }
    }
}