package repository;

import database.DatabaseConnection;
import model.Feedback;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FeedbackRepository {

    public boolean addFeedback(Feedback feedback) {
        String sql = "INSERT INTO feedback (complaint_id, user_id, rating, comments, feedback_date) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, feedback.getComplaintId());
                statement.setInt(2, feedback.getUserId());
                statement.setInt(3, feedback.getRating());
                statement.setString(4, feedback.getComments());
                statement.setString(5, feedback.getFeedbackDate());
                return statement.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            System.out.println("Error adding feedback: " + e.getMessage());
            return false;
        }
    }

    public List<Feedback> getAllFeedback() {
        List<Feedback> list = new ArrayList<>();
        String sql = "SELECT * FROM feedback ORDER BY feedback_id ASC";
        try (Connection connection = DatabaseConnection.connect();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Feedback(
                        rs.getInt("feedback_id"),
                        rs.getInt("complaint_id"),
                        rs.getInt("user_id"),
                        rs.getInt("rating"),
                        rs.getString("comments"),
                        rs.getString("feedback_date")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching feedback: " + e.getMessage());
        }
        return list;
    }

    public boolean updateFeedback(Feedback feedback) {
        String sql = "UPDATE feedback SET complaint_id = ?, user_id = ?, rating = ?, comments = ?, feedback_date = ? WHERE feedback_id = ?";
        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, feedback.getComplaintId());
                statement.setInt(2, feedback.getUserId());
                statement.setInt(3, feedback.getRating());
                statement.setString(4, feedback.getComments());
                statement.setString(5, feedback.getFeedbackDate());
                statement.setInt(6, feedback.getFeedbackId());
                return statement.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            System.out.println("Error updating feedback: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteFeedback(int feedbackId) {
        String sql = "DELETE FROM feedback WHERE feedback_id = ?";
        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, feedbackId);
                return statement.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            System.out.println("Error deleting feedback: " + e.getMessage());
            return false;
        }
    }
}
