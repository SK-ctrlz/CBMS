package view;

import controller.FeedbackController;
import model.Feedback;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class FeedbackGUI extends JFrame {

    private final FeedbackController controller;
    private int selectedFeedbackId = -1;
    private String selectedFeedbackDate;

    private JTextField complaintIdField;
    private JTextField userIdField;
    private JComboBox<Integer> ratingBox;
    private JTextField commentsField;

    private JTable feedbackTable;
    private DefaultTableModel tableModel;

    public FeedbackGUI() {
        controller = new FeedbackController();

        setTitle("Feedback Management");
        setSize(980, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel("FEEDBACK MANAGEMENT", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setBorder(BorderFactory.createEmptyBorder(15, 5, 10, 5));

        JPanel formPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Feedback Details"));

        complaintIdField = new JTextField();
        userIdField = new JTextField();
        ratingBox = new JComboBox<>(new Integer[]{5, 4, 3, 2, 1});
        commentsField = new JTextField();

        formPanel.add(new JLabel("Complaint ID:"));
        formPanel.add(complaintIdField);
        formPanel.add(new JLabel("User ID:"));
        formPanel.add(userIdField);
        formPanel.add(new JLabel("Rating (1-5):"));
        formPanel.add(ratingBox);
        formPanel.add(new JLabel("Comments:"));
        formPanel.add(commentsField);

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        topPanel.add(heading, BorderLayout.NORTH);
        topPanel.add(formPanel, BorderLayout.CENTER);

        String[] columns = {"ID", "Complaint ID", "User ID", "Rating", "Comments", "Feedback Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        feedbackTable = new JTable(tableModel);
        feedbackTable.setRowHeight(24);
        JScrollPane scrollPane = new JScrollPane(feedbackTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));
        JButton addButton = new JButton("Add Feedback");
        JButton updateButton = new JButton("Update Feedback");
        JButton deleteButton = new JButton("Delete Feedback");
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

        feedbackTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && feedbackTable.getSelectedRow() != -1) {
                int row = feedbackTable.getSelectedRow();
                selectedFeedbackId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
                complaintIdField.setText(tableModel.getValueAt(row, 1).toString());
                userIdField.setText(tableModel.getValueAt(row, 2).toString());
                ratingBox.setSelectedItem(Integer.parseInt(tableModel.getValueAt(row, 3).toString()));
                commentsField.setText(tableModel.getValueAt(row, 4).toString());
                selectedFeedbackDate = tableModel.getValueAt(row, 5).toString();
            }
        });

        addButton.addActionListener(e -> addFeedback());
        updateButton.addActionListener(e -> updateFeedback());
        deleteButton.addActionListener(e -> deleteFeedback());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> loadFeedback());

        loadFeedback();
    }

    private void addFeedback() {
        int complaintId;
        int userId;
        try {
            complaintId = Integer.parseInt(complaintIdField.getText().trim());
            userId = Integer.parseInt(userIdField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid numeric Complaint ID and User ID.");
            return;
        }

        Feedback feedback = new Feedback(
                0,
                complaintId,
                userId,
                (Integer) ratingBox.getSelectedItem(),
                commentsField.getText().trim(),
                LocalDate.now().toString()
        );

        if (controller.addFeedback(feedback)) {
            JOptionPane.showMessageDialog(this, "Feedback submitted successfully!");
            clearFields();
            loadFeedback();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to submit feedback (check Complaint ID and User ID).");
        }
    }

    private void updateFeedback() {
        if (selectedFeedbackId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a feedback row from the table.");
            return;
        }
        int complaintId;
        int userId;
        try {
            complaintId = Integer.parseInt(complaintIdField.getText().trim());
            userId = Integer.parseInt(userIdField.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid numeric Complaint ID and User ID.");
            return;
        }

        String fbDate = (selectedFeedbackDate == null || selectedFeedbackDate.isEmpty())
                ? LocalDate.now().toString()
                : selectedFeedbackDate;

        Feedback feedback = new Feedback(
                selectedFeedbackId,
                complaintId,
                userId,
                (Integer) ratingBox.getSelectedItem(),
                commentsField.getText().trim(),
                fbDate
        );

        if (controller.updateFeedback(feedback)) {
            JOptionPane.showMessageDialog(this, "Feedback updated successfully!");
            clearFields();
            loadFeedback();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update feedback.");
        }
    }

    private void deleteFeedback() {
        if (selectedFeedbackId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a feedback entry to delete.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete selected feedback?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm == JOptionPane.YES_OPTION) {
            if (controller.deleteFeedback(selectedFeedbackId)) {
                JOptionPane.showMessageDialog(this, "Feedback deleted successfully!");
                clearFields();
                loadFeedback();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete feedback.");
            }
        }
    }

    private void loadFeedback() {
        tableModel.setRowCount(0);
        List<Feedback> list = controller.getAllFeedback();
        for (Feedback f : list) {
            tableModel.addRow(new Object[]{
                    f.getFeedbackId(),
                    f.getComplaintId(),
                    f.getUserId(),
                    f.getRating(),
                    f.getComments() == null ? "" : f.getComments(),
                    f.getFeedbackDate() == null ? "" : f.getFeedbackDate()
            });
        }
    }

    private void clearFields() {
        selectedFeedbackId = -1;
        selectedFeedbackDate = null;
        complaintIdField.setText("");
        userIdField.setText("");
        ratingBox.setSelectedIndex(0);
        commentsField.setText("");
        feedbackTable.clearSelection();
    }
}
