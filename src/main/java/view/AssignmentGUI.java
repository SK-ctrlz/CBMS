package view;

import controller.AssignmentController;
import model.Assignment;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class AssignmentGUI extends JFrame {

    private final AssignmentController controller;
    private int selectedAssignmentId = -1;
    private String selectedAssignedDate;

    private JTextField complaintIdField;
    private JTextField staffIdField;
    private JTextField remarksField;
    private JComboBox<String> statusBox;

    private JTable assignmentTable;
    private DefaultTableModel tableModel;

    public AssignmentGUI() {
        controller = new AssignmentController();

        setTitle("Complaint Assignment Management");
        setSize(980, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel("COMPLAINT ASSIGNMENT MANAGEMENT", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setBorder(BorderFactory.createEmptyBorder(15, 5, 10, 5));

        JPanel formPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Assignment Details"));

        complaintIdField = new JTextField();
        staffIdField = new JTextField();
        remarksField = new JTextField();
        statusBox = new JComboBox<>(new String[]{"Assigned", "Under Review", "In Progress", "Resolved", "Rejected"});

        formPanel.add(new JLabel("Complaint ID:"));
        formPanel.add(complaintIdField);
        formPanel.add(new JLabel("Staff ID:"));
        formPanel.add(staffIdField);
        formPanel.add(new JLabel("Status:"));
        formPanel.add(statusBox);
        formPanel.add(new JLabel("Remarks:"));
        formPanel.add(remarksField);

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        topPanel.add(heading, BorderLayout.NORTH);
        topPanel.add(formPanel, BorderLayout.CENTER);

        String[] columns = {"ID", "Complaint ID", "Staff ID", "Assigned Date", "Remarks", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        assignmentTable = new JTable(tableModel);
        assignmentTable.setRowHeight(24);
        JScrollPane scrollPane = new JScrollPane(assignmentTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));
        JButton addButton = new JButton("Assign Complaint");
        JButton updateButton = new JButton("Update Assignment");
        JButton deleteButton = new JButton("Delete Assignment");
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

        assignmentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && assignmentTable.getSelectedRow() != -1) {
                int row = assignmentTable.getSelectedRow();
                selectedAssignmentId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
                complaintIdField.setText(tableModel.getValueAt(row, 1).toString());
                staffIdField.setText(tableModel.getValueAt(row, 2).toString());
                selectedAssignedDate = tableModel.getValueAt(row, 3).toString();
                remarksField.setText(tableModel.getValueAt(row, 4).toString());
                statusBox.setSelectedItem(tableModel.getValueAt(row, 5).toString());
            }
        });

        addButton.addActionListener(e -> addAssignment());
        updateButton.addActionListener(e -> updateAssignment());
        deleteButton.addActionListener(e -> deleteAssignment());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> loadAssignments());

        loadAssignments();
    }

    private void addAssignment() {
        int complaintId;
        int staffId;
        try {
            complaintId = Integer.parseInt(complaintIdField.getText().trim());
            staffId = Integer.parseInt(staffIdField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid numeric Complaint ID and Staff ID.");
            return;
        }

        Assignment assignment = new Assignment(
                0,
                complaintId,
                staffId,
                LocalDate.now().toString(),
                remarksField.getText().trim(),
                statusBox.getSelectedItem().toString()
        );

        if (controller.addAssignment(assignment)) {
            JOptionPane.showMessageDialog(this, "Complaint assigned successfully!");
            clearFields();
            loadAssignments();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to assign complaint (check Complaint ID and Staff ID).");
        }
    }

    private void updateAssignment() {
        if (selectedAssignmentId == -1) {
            JOptionPane.showMessageDialog(this, "Please select an assignment from the table.");
            return;
        }
        int complaintId;
        int staffId;
        try {
            complaintId = Integer.parseInt(complaintIdField.getText().trim());
            staffId = Integer.parseInt(staffIdField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid numeric Complaint ID and Staff ID.");
            return;
        }

        String assignedDate = (selectedAssignedDate == null || selectedAssignedDate.isEmpty())
                ? LocalDate.now().toString()
                : selectedAssignedDate;

        Assignment assignment = new Assignment(
                selectedAssignmentId,
                complaintId,
                staffId,
                assignedDate,
                remarksField.getText().trim(),
                statusBox.getSelectedItem().toString()
        );

        if (controller.updateAssignment(assignment)) {
            JOptionPane.showMessageDialog(this, "Assignment updated successfully!");
            clearFields();
            loadAssignments();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update assignment.");
        }
    }

    private void deleteAssignment() {
        if (selectedAssignmentId == -1) {
            JOptionPane.showMessageDialog(this, "Please select an assignment to delete.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete selected assignment?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm == JOptionPane.YES_OPTION) {
            if (controller.deleteAssignment(selectedAssignmentId)) {
                JOptionPane.showMessageDialog(this, "Assignment deleted successfully!");
                clearFields();
                loadAssignments();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete assignment.");
            }
        }
    }

    private void loadAssignments() {
        tableModel.setRowCount(0);
        List<Assignment> list = controller.getAllAssignments();
        for (Assignment a : list) {
            tableModel.addRow(new Object[]{
                    a.getAssignmentId(),
                    a.getComplaintId(),
                    a.getStaffId(),
                    a.getAssignedDate() == null ? "" : a.getAssignedDate(),
                    a.getRemarks() == null ? "" : a.getRemarks(),
                    a.getStatus()
            });
        }
    }

    private void clearFields() {
        selectedAssignmentId = -1;
        selectedAssignedDate = null;
        complaintIdField.setText("");
        staffIdField.setText("");
        remarksField.setText("");
        statusBox.setSelectedIndex(0);
        assignmentTable.clearSelection();
    }
}
