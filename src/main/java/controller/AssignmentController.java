package controller;

import model.Assignment;
import service.AssignmentService;

import java.util.List;

public class AssignmentController {

    private final AssignmentService service;

    public AssignmentController() {
        this.service = new AssignmentService();
    }

    public boolean addAssignment(Assignment assignment) { return service.addAssignment(assignment); }
    public List<Assignment> getAllAssignments() { return service.getAllAssignments(); }
    public boolean updateAssignment(Assignment assignment) { return service.updateAssignment(assignment); }
    public boolean deleteAssignment(int assignmentId) { return service.deleteAssignment(assignmentId); }
}
