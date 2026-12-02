package model;

public class Department {

    private int departmentId;
    private String departmentName;
    private String headName;
    private String contactEmail;
    private String description;

    public Department() {
    }

    public Department(int departmentId, String departmentName, String headName,
                      String contactEmail, String description) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.headName = headName;
        this.contactEmail = contactEmail;
        this.description = description;
    }

    public int getDepartmentId() { return departmentId; }
    public void setDepartmentId(int departmentId) { this.departmentId = departmentId; }

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }

    public String getHeadName() { return headName; }
    public void setHeadName(String headName) { this.headName = headName; }

    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
