package service;

import model.Staff;
import repository.StaffRepository;

import java.util.List;

public class StaffService {

    private final StaffRepository repository;

    public StaffService() {
        this.repository = new StaffRepository();
    }

    public boolean addStaff(Staff staff) {
        return repository.addStaff(staff);
    }

    public List<Staff> getAllStaff() {
        return repository.getAllStaff();
    }

    public boolean updateStaff(Staff staff) {
        return repository.updateStaff(staff);
    }

    public boolean deleteStaff(int staffId) {
        return repository.deleteStaff(staffId);
    }
}
