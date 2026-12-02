import controller.ComplaintController;
import controller.DepartmentController;
import controller.UserController;
import database.DatabaseInitializer;

public class ControllerTest {

    public static void main(String[] args) {
        DatabaseInitializer.createTables();

        UserController userController = new UserController();
        DepartmentController departmentController = new DepartmentController();
        ComplaintController complaintController = new ComplaintController();

        System.out.println("Users: " + userController.getAllUsers().size());
        System.out.println("Departments: " + departmentController.getAllDepartments().size());
        System.out.println("Complaints: " + complaintController.getAllComplaints().size());
    }
}
