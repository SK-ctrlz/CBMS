package controller;

import model.Complaint;
import service.ComplaintService;

import java.util.List;

public class ComplaintController {

    private final ComplaintService service;

    public ComplaintController() {
        this.service = new ComplaintService();
    }

    public boolean addComplaint(Complaint complaint) { return service.addComplaint(complaint); }
    public List<Complaint> getAllComplaints() { return service.getAllComplaints(); }
    public List<Complaint> searchComplaints(String keyword, String statusFilter) {
        return service.searchComplaints(keyword, statusFilter);
    }
    public boolean updateComplaint(Complaint complaint) { return service.updateComplaint(complaint); }
    public boolean deleteComplaint(int complaintId) { return service.deleteComplaint(complaintId); }
}
