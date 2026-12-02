package view;

import controller.StaffController;
import model.Staff;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StaffGUI extends JFrame {

    private final StaffController controller;
    private int selectedStaffId = -1;

    private JTextField nameField;
    private JTextField phoneField;
    private JTextField emailField;
    private JTextField departmentIdField;
    private JTextField designationField;

    private JTable staffTable;
    private DefaultTableModel tableModel;

    public StaffGUI() {
        controller = new StaffController();

        setTitle("Staff Management");
        setSize(980, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel("STAFF MANAGEMENT", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setBorder(BorderFactory.createEmptyBorder(15, 5, 10, 5));

        JPanel formPanel = new JPanel(new GridLayout(3, 4, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Staff Details"));

        nameField = new JTextField();
        phoneField = new JTextField();
        emailField = new JTextField();
        departmentIdField = new JTextField();
        designationField = new JTextField();

        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);
        formPanel.add(new JLabel("Department ID:"));
        formPanel.add(departmentIdField);
        formPanel.add(new JLabel("Designation:"));
        formPanel.add(designationField);
        formPanel.add(new JLabel(""));
        formPanel.add(new JLabel(""));

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        topPanel.add(heading, BorderLayout.NORTH);
        topPanel.add(formPanel, BorderLayout.CENTER);

        String[] columns = {"ID", "Name", "Phone", "Email", "Department ID", "Designation"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        staffTable = new JTable(tableModel);
        staffTable.setRowHeight(24);
        JScrollPane scrollPane = new JScrollPane(staffTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));
        JButton addButton = new JButton("Add Staff");
        JButton updateButton = new JButton("Update Staff");
        JButton deleteButton = new JButton("Delete Staff");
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

        staffTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && staffTable.getSelectedRow() != -1) {
                int row = staffTable.getSelectedRow();
                selectedStaffId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
                nameField.setText(tableModel.getValueAt(row, 1).toString());
                phoneField.setText(tableModel.getValueAt(row, 2).toString());
                emailField.setText(tableModel.getValueAt(row, 3).toString());
                departmentIdField.setText(tableModel.getValueAt(row, 4).toString());
                designationField.setText(tableModel.getValueAt(row, 5).toString());
            }
        });

        addButton.addActionListener(e -> addStaff());
        updateButton.addActionListener(e -> updateStaff());
        deleteButton.addActionListener(e -> deleteStaff());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> loadStaff());

        loadStaff();
    }

    private void addStaff() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Staff name is required.");
            return;
        }
        int deptId;
        try {
            deptId = Integer.parseInt(departmentIdField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric Department ID.");
            return;
        }

        Staff staff = new Staff(
                0,
                name,
                phoneField.getText().trim(),
                emailField.getText().trim(),
                deptId,
                designationField.getText().trim()
        );
        if (controller.addStaff(staff)) {
            JOptionPane.showMessageDialog(this, "Staff member added successfully!");
            clearFields();
            loadStaff();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add staff (check Department ID).");
        }
    }

    private void updateStaff() {
        if (selectedStaffId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a staff member from the table.");
            return;
        }
        int deptId;
        try {
            deptId = Integer.parseInt(departmentIdField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric Department ID.");
            return;
        }

        Staff staff = new Staff(
                selectedStaffId,
                nameField.getText().trim(),
                phoneField.getText().trim(),
                emailField.getText().trim(),
                deptId,
                designationField.getText().trim()
        );
        if (controller.updateStaff(staff)) {
            JOptionPane.showMessageDialog(this, "Staff member updated successfully!");
            clearFields();
            loadStaff();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update staff member.");
        }
    }

    private void deleteStaff() {
        if (selectedStaffId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a staff member to delete.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete selected staff member?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm == JOptionPane.YES_OPTION) {
            if (controller.deleteStaff(selectedStaffId)) {
                JOptionPane.showMessageDialog(this, "Staff member deleted successfully!");
                clearFields();
                loadStaff();
            } else {
                JOptionPane.showMessageDialog(this, "Cannot delete staff member (linked assignments may exist).");
            }
        }
    }

    private void loadStaff() {
        tableModel.setRowCount(0);
        List<Staff> list = controller.getAllStaff();
        for (Staff s : list) {
            tableModel.addRow(new Object[]{
                    s.getStaffId(),
                    s.getName(),
                    s.getPhone() == null ? "" : s.getPhone(),
                    s.getEmail() == null ? "" : s.getEmail(),
                    s.getDepartmentId(),
                    s.getDesignation() == null ? "" : s.getDesignation()
            });
        }
    }

    private void clearFields() {
        selectedStaffId = -1;
        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        departmentIdField.setText("");
        designationField.setText("");
        staffTable.clearSelection();
    }
}
