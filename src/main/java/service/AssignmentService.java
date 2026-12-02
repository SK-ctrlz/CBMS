package service;

import model.Assignment;
import repository.AssignmentRepository;

import java.util.List;

public class AssignmentService {

    private final AssignmentRepository repository;

    public AssignmentService() {
        this.repository = new AssignmentRepository();
    }

    public boolean addAssignment(Assignment assignment) {
        return repository.addAssignment(assignment);
    }

    public List<Assignment> getAllAssignments() {
        return repository.getAllAssignments();
    }

    public boolean updateAssignment(Assignment assignment) {
        return repository.updateAssignment(assignment);
    }

    public boolean deleteAssignment(int assignmentId) {
        return repository.deleteAssignment(assignmentId);
    }
}
