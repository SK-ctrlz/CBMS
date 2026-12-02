package view;

import controller.ComplaintController;
import model.Complaint;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class ComplaintGUI extends JFrame {

    private final ComplaintController controller;
    private int selectedComplaintId = -1;
    private String selectedCreatedDate;

    private JTextField userIdField;
    private JTextField departmentIdField;
    private JTextField categoryField;
    private JTextField subjectField;
    private JTextField descriptionField;
    private JComboBox<String> priorityBox;
    private JComboBox<String> statusBox;

    private JTextField searchField;
    private JComboBox<String> filterStatusBox;

    private JTable complaintTable;
    private DefaultTableModel tableModel;

    public ComplaintGUI() {
        controller = new ComplaintController();

        setTitle("Complaint Management");
        setSize(1100, 720);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel("COMPLAINT MANAGEMENT", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setBorder(BorderFactory.createEmptyBorder(12, 5, 8, 5));

        JPanel formPanel = new JPanel(new GridLayout(4, 4, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Complaint Details"));

        userIdField = new JTextField();
        departmentIdField = new JTextField();
        categoryField = new JTextField();
        subjectField = new JTextField();
        descriptionField = new JTextField();
        priorityBox = new JComboBox<>(new String[]{"Low", "Medium", "High", "Critical"});
        statusBox = new JComboBox<>(new String[]{"Pending", "Assigned", "Under Review", "In Progress", "Resolved", "Rejected"});

        formPanel.add(new JLabel("User ID:"));
        formPanel.add(userIdField);
        formPanel.add(new JLabel("Department ID:"));
        formPanel.add(departmentIdField);
        formPanel.add(new JLabel("Category:"));
        formPanel.add(categoryField);
        formPanel.add(new JLabel("Priority:"));
        formPanel.add(priorityBox);
        formPanel.add(new JLabel("Subject:"));
        formPanel.add(subjectField);
        formPanel.add(new JLabel("Status:"));
        formPanel.add(statusBox);
        formPanel.add(new JLabel("Description:"));
        formPanel.add(descriptionField);
        formPanel.add(new JLabel(""));
        formPanel.add(new JLabel(""));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        searchField = new JTextField(22);
        filterStatusBox = new JComboBox<>(new String[]{"All", "Pending", "Assigned", "Under Review", "In Progress", "Resolved", "Rejected"});
        JButton searchButton = new JButton("Search / Filter");
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        searchPanel.add(new JLabel("Status:"));
        searchPanel.add(filterStatusBox);
        searchPanel.add(searchButton);

        JPanel topPanel = new JPanel(new BorderLayout(8, 8));
        topPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        topPanel.add(heading, BorderLayout.NORTH);
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(searchPanel, BorderLayout.SOUTH);

        String[] columns = {"ID", "User ID", "Dept ID", "Category", "Subject", "Description", "Priority", "Status", "Created Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        complaintTable = new JTable(tableModel);
        complaintTable.setRowHeight(24);
        JScrollPane scrollPane = new JScrollPane(complaintTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));
        JButton addButton = new JButton("Book Complaint");
        JButton updateButton = new JButton("Update Complaint");
        JButton deleteButton = new JButton("Delete Complaint");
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

        complaintTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && complaintTable.getSelectedRow() != -1) {
                int row = complaintTable.getSelectedRow();
                selectedComplaintId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
                userIdField.setText(tableModel.getValueAt(row, 1).toString());
                departmentIdField.setText(tableModel.getValueAt(row, 2).toString());
                categoryField.setText(tableModel.getValueAt(row, 3).toString());
                subjectField.setText(tableModel.getValueAt(row, 4).toString());
                descriptionField.setText(tableModel.getValueAt(row, 5).toString());
                priorityBox.setSelectedItem(tableModel.getValueAt(row, 6).toString());
                statusBox.setSelectedItem(tableModel.getValueAt(row, 7).toString());
                selectedCreatedDate = tableModel.getValueAt(row, 8).toString();
            }
        });

        addButton.addActionListener(e -> addComplaint());
        updateButton.addActionListener(e -> updateComplaint());
        deleteButton.addActionListener(e -> deleteComplaint());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> loadComplaints(controller.getAllComplaints()));
        searchButton.addActionListener(e -> loadComplaints(
                controller.searchComplaints(searchField.getText(), filterStatusBox.getSelectedItem().toString())
        ));

        loadComplaints(controller.getAllComplaints());
    }

    private void addComplaint() {
        int userId;
        int deptId;
        try {
            userId = Integer.parseInt(userIdField.getText().trim());
            deptId = Integer.parseInt(departmentIdField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid numeric User ID and Department ID.");
            return;
        }

        String category = categoryField.getText().trim();
        String subject = subjectField.getText().trim();
        if (category.isEmpty() || subject.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Category and Subject are required.");
            return;
        }

        Complaint complaint = new Complaint(
                0,
                userId,
                deptId,
                category,
                subject,
                descriptionField.getText().trim(),
                priorityBox.getSelectedItem().toString(),
                statusBox.getSelectedItem().toString(),
                LocalDate.now().toString()
        );

        if (controller.addComplaint(complaint)) {
            JOptionPane.showMessageDialog(this, "Complaint booked successfully!");
            clearFields();
            loadComplaints(controller.getAllComplaints());
        } else {
            JOptionPane.showMessageDialog(this, "Failed to book complaint (check User ID and Department ID).");
        }
    }

    private void updateComplaint() {
        if (selectedComplaintId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a complaint from the table.");
            return;
        }
        int userId;
        int deptId;
        try {
            userId = Integer.parseInt(userIdField.getText().trim());
            deptId = Integer.parseInt(departmentIdField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid numeric User ID and Department ID.");
            return;
        }

        String createdDate = (selectedCreatedDate == null || selectedCreatedDate.isEmpty())
                ? LocalDate.now().toString()
                : selectedCreatedDate;

        Complaint complaint = new Complaint(
                selectedComplaintId,
                userId,
                deptId,
                categoryField.getText().trim(),
                subjectField.getText().trim(),
                descriptionField.getText().trim(),
                priorityBox.getSelectedItem().toString(),
                statusBox.getSelectedItem().toString(),
                createdDate
        );

        if (controller.updateComplaint(complaint)) {
            JOptionPane.showMessageDialog(this, "Complaint updated successfully!");
            clearFields();
            loadComplaints(controller.getAllComplaints());
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update complaint.");
        }
    }

    private void deleteComplaint() {
        if (selectedComplaintId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a complaint to delete.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete selected complaint?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm == JOptionPane.YES_OPTION) {
            if (controller.deleteComplaint(selectedComplaintId)) {
                JOptionPane.showMessageDialog(this, "Complaint deleted successfully!");
                clearFields();
                loadComplaints(controller.getAllComplaints());
            } else {
                JOptionPane.showMessageDialog(this, "Cannot delete complaint (linked assignments or feedback exist).");
            }
        }
    }

    private void loadComplaints(List<Complaint> list) {
        tableModel.setRowCount(0);
        for (Complaint c : list) {
            tableModel.addRow(new Object[]{
                    c.getComplaintId(),
                    c.getUserId(),
                    c.getDepartmentId(),
                    c.getCategory(),
                    c.getSubject(),
                    c.getDescription() == null ? "" : c.getDescription(),
                    c.getPriority(),
                    c.getStatus(),
                    c.getCreatedDate() == null ? "" : c.getCreatedDate()
            });
        }
    }

    private void clearFields() {
        selectedComplaintId = -1;
        selectedCreatedDate = null;
        userIdField.setText("");
        departmentIdField.setText("");
        categoryField.setText("");
        subjectField.setText("");
        descriptionField.setText("");
        priorityBox.setSelectedIndex(0);
        statusBox.setSelectedIndex(0);
        complaintTable.clearSelection();
    }
}
