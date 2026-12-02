import database.DatabaseInitializer;
import model.User;
import repository.UserRepository;

import java.util.List;

public class UserTest {

    public static void main(String[] args) {
        DatabaseInitializer.createTables();
        UserRepository repository = new UserRepository();

        User user = new User(0, "Test User", "9000012345", "testuser@example.com", "Kolkata", "2026-11-30");
        repository.addUser(user);

        List<User> users = repository.getAllUsers();
        System.out.println("Total users: " + users.size());
        for (User u : users) {
            System.out.println("ID: " + u.getUserId() + " | Name: " + u.getName() + " | Email: " + u.getEmail());
        }
    }
}
