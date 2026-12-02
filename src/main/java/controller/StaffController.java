package controller;

import model.Staff;
import service.StaffService;

import java.util.List;

public class StaffController {

    private final StaffService service;

    public StaffController() {
        this.service = new StaffService();
    }

    public boolean addStaff(Staff staff) { return service.addStaff(staff); }
    public List<Staff> getAllStaff() { return service.getAllStaff(); }
    public boolean updateStaff(Staff staff) { return service.updateStaff(staff); }
    public boolean deleteStaff(int staffId) { return service.deleteStaff(staffId); }
}
