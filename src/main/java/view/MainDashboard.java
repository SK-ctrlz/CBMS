package view;

import database.DatabaseInitializer;

import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {

    public MainDashboard() {
        setTitle("Complaint Booking Management System (CBMS)");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));

        JLabel titleLabel = new JLabel(
                "COMPLAINT BOOKING MANAGEMENT SYSTEM",
                SwingConstants.CENTER
        );
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel subtitleLabel = new JLabel(
                "Manage users, departments, staff, complaints, assignments and feedback",
                SwingConstants.CENTER
        );
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel headerPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 15, 10));
        headerPanel.add(titleLabel);
        headerPanel.add(subtitleLabel);

        JPanel modulePanel = new JPanel(new GridLayout(3, 2, 15, 15));
        modulePanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 25, 40));

        JButton userButton = createModuleButton("User Management");
        JButton departmentButton = createModuleButton("Department Management");
        JButton staffButton = createModuleButton("Staff Management");
        JButton complaintButton = createModuleButton("Complaint Management");
        JButton assignmentButton = createModuleButton("Complaint Assignment");
        JButton feedbackButton = createModuleButton("Feedback Management");

        modulePanel.add(userButton);
        modulePanel.add(departmentButton);
        modulePanel.add(staffButton);
        modulePanel.add(complaintButton);
        modulePanel.add(assignmentButton);
        modulePanel.add(feedbackButton);

        JLabel footerLabel = new JLabel(
                "Powered by Java Swing, JDBC and SQLite",
                SwingConstants.CENTER
        );
        footerLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 15, 10));

        add(headerPanel, BorderLayout.NORTH);
        add(modulePanel, BorderLayout.CENTER);
        add(footerLabel, BorderLayout.SOUTH);

        userButton.addActionListener(e -> openModule(new UserGUI()));
        departmentButton.addActionListener(e -> openModule(new DepartmentGUI()));
        staffButton.addActionListener(e -> openModule(new StaffGUI()));
        complaintButton.addActionListener(e -> openModule(new ComplaintGUI()));
        assignmentButton.addActionListener(e -> openModule(new AssignmentGUI()));
        feedbackButton.addActionListener(e -> openModule(new FeedbackGUI()));
    }

    private JButton createModuleButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setFocusPainted(false);
        return button;
    }

    private void openModule(JFrame module) {
        module.setLocationRelativeTo(this);
        module.setVisible(true);
    }

    public static void main(String[] args) {
        DatabaseInitializer.createTables();
        SwingUtilities.invokeLater(() -> {
            MainDashboard dashboard = new MainDashboard();
            dashboard.setVisible(true);
        });
    }
}
