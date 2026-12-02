package controller;

import model.Department;
import service.DepartmentService;

import java.util.List;

public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController() {
        this.service = new DepartmentService();
    }

    public boolean addDepartment(Department department) { return service.addDepartment(department); }
    public List<Department> getAllDepartments() { return service.getAllDepartments(); }
    public boolean updateDepartment(Department department) { return service.updateDepartment(department); }
    public boolean deleteDepartment(int departmentId) { return service.deleteDepartment(departmentId); }
}
