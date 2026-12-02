package model;

public class Assignment {

    private int assignmentId;
    private int complaintId;
    private int staffId;
    private String assignedDate;
    private String remarks;
    private String status;

    public Assignment() {
    }

    public Assignment(int assignmentId, int complaintId, int staffId,
                      String assignedDate, String remarks, String status) {
        this.assignmentId = assignmentId;
        this.complaintId = complaintId;
        this.staffId = staffId;
        this.assignedDate = assignedDate;
        this.remarks = remarks;
        this.status = status;
    }

    public int getAssignmentId() { return assignmentId; }
    public void setAssignmentId(int assignmentId) { this.assignmentId = assignmentId; }

    public int getComplaintId() { return complaintId; }
    public void setComplaintId(int complaintId) { this.complaintId = complaintId; }

    public int getStaffId() { return staffId; }
    public void setStaffId(int staffId) { this.staffId = staffId; }

    public String getAssignedDate() { return assignedDate; }
    public void setAssignedDate(String assignedDate) { this.assignedDate = assignedDate; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
