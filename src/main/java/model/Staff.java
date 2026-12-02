package model;

public class Staff {

    private int staffId;
    private String name;
    private String phone;
    private String email;
    private int departmentId;
    private String designation;

    public Staff() {
    }

    public Staff(int staffId, String name, String phone, String email,
                 int departmentId, String designation) {
        this.staffId = staffId;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.departmentId = departmentId;
        this.designation = designation;
    }

    public int getStaffId() { return staffId; }
    public void setStaffId(int staffId) { this.staffId = staffId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getDepartmentId() { return departmentId; }
    public void setDepartmentId(int departmentId) { this.departmentId = departmentId; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }
}
