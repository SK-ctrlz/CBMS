package service;

import model.Department;
import repository.DepartmentRepository;

import java.util.List;

public class DepartmentService {

    private final DepartmentRepository repository;

    public DepartmentService() {
        this.repository = new DepartmentRepository();
    }

    public boolean addDepartment(Department department) {
        return repository.addDepartment(department);
    }

    public List<Department> getAllDepartments() {
        return repository.getAllDepartments();
    }

    public boolean updateDepartment(Department department) {
        return repository.updateDepartment(department);
    }

    public boolean deleteDepartment(int departmentId) {
        return repository.deleteDepartment(departmentId);
    }
}
