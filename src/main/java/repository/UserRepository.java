package repository;

import database.DatabaseConnection;
import model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserRepository {

    public boolean addUser(User user) {
        String sql = "INSERT INTO users (name, phone, email, address, registered_date) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, user.getName());
                statement.setString(2, user.getPhone());
                statement.setString(3, user.getEmail());
                statement.setString(4, user.getAddress());
                statement.setString(5, user.getRegisteredDate());
                return statement.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            System.out.println("Error adding user: " + e.getMessage());
            return false;
        }
    }

    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users ORDER BY user_id ASC";
        try (Connection connection = DatabaseConnection.connect();
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {
            while (rs.next()) {
                users.add(new User(
                        rs.getInt("user_id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("address"),
                        rs.getString("registered_date")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching users: " + e.getMessage());
        }
        return users;
    }

    public boolean updateUser(User user) {
        String sql = "UPDATE users SET name = ?, phone = ?, email = ?, address = ?, registered_date = ? WHERE user_id = ?";
        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, user.getName());
                statement.setString(2, user.getPhone());
                statement.setString(3, user.getEmail());
                statement.setString(4, user.getAddress());
                statement.setString(5, user.getRegisteredDate());
                statement.setInt(6, user.getUserId());
                return statement.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            System.out.println("Error updating user: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteUser(int userId) {
        String sql = "DELETE FROM users WHERE user_id = ?";
        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, userId);
                return statement.executeUpdate() == 1;
            }
        } catch (SQLException e) {
            System.out.println("Error deleting user: " + e.getMessage());
            return false;
        }
    }

    public boolean isPhoneRegistered(String phone) {
        String sql = "SELECT COUNT(*) FROM users WHERE TRIM(phone) = ?";
        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, phone.trim());
                try (ResultSet rs = statement.executeQuery()) {
                    return rs.next() && rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean isEmailRegistered(String email) {
        String sql = "SELECT COUNT(*) FROM users WHERE LOWER(TRIM(email)) = LOWER(?)";
        try (Connection connection = DatabaseConnection.connect()) {
            if (connection == null) return false;
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, email.trim());
                try (ResultSet rs = statement.executeQuery()) {
                    return rs.next() && rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            return false;
        }
    }
}
