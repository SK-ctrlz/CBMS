package model;

public class Complaint {

    private int complaintId;
    private int userId;
    private int departmentId;
    private String category;
    private String subject;
    private String description;
    private String priority;
    private String status;
    private String createdDate;

    public Complaint() {
    }

    public Complaint(int complaintId, int userId, int departmentId, String category,
                     String subject, String description, String priority,
                     String status, String createdDate) {
        this.complaintId = complaintId;
        this.userId = userId;
        this.departmentId = departmentId;
        this.category = category;
        this.subject = subject;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.createdDate = createdDate;
    }

    public int getComplaintId() { return complaintId; }
    public void setComplaintId(int complaintId) { this.complaintId = complaintId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getDepartmentId() { return departmentId; }
    public void setDepartmentId(int departmentId) { this.departmentId = departmentId; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCreatedDate() { return createdDate; }
    public void setCreatedDate(String createdDate) { this.createdDate = createdDate; }
}
