package service;

import model.Complaint;
import repository.ComplaintRepository;

import java.util.List;

public class ComplaintService {

    private final ComplaintRepository repository;

    public ComplaintService() {
        this.repository = new ComplaintRepository();
    }

    public boolean addComplaint(Complaint complaint) {
        return repository.addComplaint(complaint);
    }

    public List<Complaint> getAllComplaints() {
        return repository.getAllComplaints();
    }

    public List<Complaint> searchComplaints(String keyword, String statusFilter) {
        return repository.searchComplaints(keyword, statusFilter);
    }

    public boolean updateComplaint(Complaint complaint) {
        return repository.updateComplaint(complaint);
    }

    public boolean deleteComplaint(int complaintId) {
        return repository.deleteComplaint(complaintId);
    }
}
