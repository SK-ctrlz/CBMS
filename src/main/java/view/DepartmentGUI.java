package view;

import controller.DepartmentController;
import model.Department;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DepartmentGUI extends JFrame {

    private final DepartmentController controller;
    private int selectedDepartmentId = -1;

    private JTextField nameField;
    private JTextField headField;
    private JTextField emailField;
    private JTextField descriptionField;

    private JTable departmentTable;
    private DefaultTableModel tableModel;

    public DepartmentGUI() {
        controller = new DepartmentController();

        setTitle("Department Management");
        setSize(980, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel("DEPARTMENT MANAGEMENT", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setBorder(BorderFactory.createEmptyBorder(15, 5, 10, 5));

        JPanel formPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Department Details"));

        nameField = new JTextField();
        headField = new JTextField();
        emailField = new JTextField();
        descriptionField = new JTextField();

        formPanel.add(new JLabel("Department Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Department Head:"));
        formPanel.add(headField);
        formPanel.add(new JLabel("Contact Email:"));
        formPanel.add(emailField);
        formPanel.add(new JLabel("Description:"));
        formPanel.add(descriptionField);

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        topPanel.add(heading, BorderLayout.NORTH);
        topPanel.add(formPanel, BorderLayout.CENTER);

        String[] columns = {"ID", "Department Name", "Head", "Contact Email", "Description"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        departmentTable = new JTable(tableModel);
        departmentTable.setRowHeight(24);
        JScrollPane scrollPane = new JScrollPane(departmentTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));
        JButton addButton = new JButton("Add Department");
        JButton updateButton = new JButton("Update Department");
        JButton deleteButton = new JButton("Delete Department");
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

        departmentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && departmentTable.getSelectedRow() != -1) {
                int row = departmentTable.getSelectedRow();
                selectedDepartmentId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
                nameField.setText(tableModel.getValueAt(row, 1).toString());
                headField.setText(tableModel.getValueAt(row, 2).toString());
                emailField.setText(tableModel.getValueAt(row, 3).toString());
                descriptionField.setText(tableModel.getValueAt(row, 4).toString());
            }
        });

        addButton.addActionListener(e -> addDepartment());
        updateButton.addActionListener(e -> updateDepartment());
        deleteButton.addActionListener(e -> deleteDepartment());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> loadDepartments());

        loadDepartments();
    }

    private void addDepartment() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Department name is required.");
            return;
        }
        Department dept = new Department(
                0,
                name,
                headField.getText().trim(),
                emailField.getText().trim(),
                descriptionField.getText().trim()
        );
        if (controller.addDepartment(dept)) {
            JOptionPane.showMessageDialog(this, "Department added successfully!");
            clearFields();
            loadDepartments();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add department (name may already exist).");
        }
    }

    private void updateDepartment() {
        if (selectedDepartmentId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a department from the table.");
            return;
        }
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Department name is required.");
            return;
        }
        Department dept = new Department(
                selectedDepartmentId,
                name,
                headField.getText().trim(),
                emailField.getText().trim(),
                descriptionField.getText().trim()
        );
        if (controller.updateDepartment(dept)) {
            JOptionPane.showMessageDialog(this, "Department updated successfully!");
            clearFields();
            loadDepartments();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update department.");
        }
    }

    private void deleteDepartment() {
        if (selectedDepartmentId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a department to delete.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete selected department?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm == JOptionPane.YES_OPTION) {
            if (controller.deleteDepartment(selectedDepartmentId)) {
                JOptionPane.showMessageDialog(this, "Department deleted successfully!");
                clearFields();
                loadDepartments();
            } else {
                JOptionPane.showMessageDialog(this, "Cannot delete department (linked staff or complaints exist).");
            }
        }
    }

    private void loadDepartments() {
        tableModel.setRowCount(0);
        List<Department> list = controller.getAllDepartments();
        for (Department d : list) {
            tableModel.addRow(new Object[]{
                    d.getDepartmentId(),
                    d.getDepartmentName(),
                    d.getHeadName() == null ? "" : d.getHeadName(),
                    d.getContactEmail() == null ? "" : d.getContactEmail(),
                    d.getDescription() == null ? "" : d.getDescription()
            });
        }
    }

    private void clearFields() {
        selectedDepartmentId = -1;
        nameField.setText("");
        headField.setText("");
        emailField.setText("");
        descriptionField.setText("");
        departmentTable.clearSelection();
    }
}
