package view;

import controller.UserController;
import model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class UserGUI extends JFrame {

    private final UserController controller;
    private int selectedUserId = -1;
    private String selectedRegisteredDate;

    private JTextField nameField;
    private JTextField phoneField;
    private JTextField emailField;
    private JTextField addressField;

    private JTable userTable;
    private DefaultTableModel tableModel;

    public UserGUI() {
        controller = new UserController();

        setTitle("User Management");
        setSize(980, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel("USER MANAGEMENT", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setBorder(BorderFactory.createEmptyBorder(15, 5, 10, 5));

        JPanel formPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("User Details"));

        nameField = new JTextField();
        phoneField = new JTextField();
        emailField = new JTextField();
        addressField = new JTextField();

        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);
        formPanel.add(new JLabel("Address:"));
        formPanel.add(addressField);

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        topPanel.add(heading, BorderLayout.NORTH);
        topPanel.add(formPanel, BorderLayout.CENTER);

        String[] columns = {"ID", "Name", "Phone", "Email", "Address", "Registered Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        userTable = new JTable(tableModel);
        userTable.setRowHeight(24);
        JScrollPane scrollPane = new JScrollPane(userTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));
        JButton addButton = new JButton("Add User");
        JButton updateButton = new JButton("Update User");
        JButton deleteButton = new JButton("Delete User");
        JButton clearButton = new JButton("Clear");
        JButton refreshButton = new JButton("Refresh");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        userTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && userTable.getSelectedRow() != -1) {
                int row = userTable.getSelectedRow();
                selectedUserId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
                nameField.setText(tableModel.getValueAt(row, 1).toString());
                phoneField.setText(tableModel.getValueAt(row, 2).toString());
                emailField.setText(tableModel.getValueAt(row, 3).toString());
                addressField.setText(tableModel.getValueAt(row, 4).toString());
                selectedRegisteredDate = tableModel.getValueAt(row, 5).toString();
            }
        });

        addButton.addActionListener(e -> addUser());
        updateButton.addActionListener(e -> updateUser());
        deleteButton.addActionListener(e -> deleteUser());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> loadUsers());

        loadUsers();
    }

    private void addUser() {
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name is required.");
            return;
        }
        if (!phone.isEmpty() && controller.isPhoneRegistered(phone)) {
            JOptionPane.showMessageDialog(this, "Phone number is already registered.");
            return;
        }
        if (!email.isEmpty() && controller.isEmailRegistered(email)) {
            JOptionPane.showMessageDialog(this, "Email is already registered.");
            return;
        }

        User user = new User(0, name, phone, email, address, LocalDate.now().toString());
        if (controller.addUser(user)) {
            JOptionPane.showMessageDialog(this, "User added successfully!");
            clearFields();
            loadUsers();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add user.");
        }
    }

    private void updateUser() {
        if (selectedUserId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user from the table.");
            return;
        }
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name is required.");
            return;
        }

        String regDate = (selectedRegisteredDate == null || selectedRegisteredDate.isEmpty())
                ? LocalDate.now().toString()
                : selectedRegisteredDate;

        User user = new User(
                selectedUserId,
                name,
                phoneField.getText().trim(),
                emailField.getText().trim(),
                addressField.getText().trim(),
                regDate
        );

        if (controller.updateUser(user)) {
            JOptionPane.showMessageDialog(this, "User updated successfully!");
            clearFields();
            loadUsers();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update user.");
        }
    }

    private void deleteUser() {
        if (selectedUserId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user to delete.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete selected user?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm == JOptionPane.YES_OPTION) {
            if (controller.deleteUser(selectedUserId)) {
                JOptionPane.showMessageDialog(this, "User deleted successfully!");
                clearFields();
                loadUsers();
            } else {
                JOptionPane.showMessageDialog(this, "Cannot delete user (linked complaints or feedback may exist).");
            }
        }
    }

    private void loadUsers() {
        tableModel.setRowCount(0);
        List<User> users = controller.getAllUsers();
        for (User u : users) {
            tableModel.addRow(new Object[]{
                    u.getUserId(),
                    u.getName(),
                    u.getPhone() == null ? "" : u.getPhone(),
                    u.getEmail() == null ? "" : u.getEmail(),
                    u.getAddress() == null ? "" : u.getAddress(),
                    u.getRegisteredDate() == null ? "" : u.getRegisteredDate()
            });
        }
    }

    private void clearFields() {
        selectedUserId = -1;
        selectedRegisteredDate = null;
        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        addressField.setText("");
        userTable.clearSelection();
    }
}
