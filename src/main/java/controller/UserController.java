package controller;

import model.User;
import service.UserService;

import java.util.List;

public class UserController {

    private final UserService service;

    public UserController() {
        this.service = new UserService();
    }

    public boolean addUser(User user) { return service.addUser(user); }
    public List<User> getAllUsers() { return service.getAllUsers(); }
    public boolean updateUser(User user) { return service.updateUser(user); }
    public boolean deleteUser(int userId) { return service.deleteUser(userId); }
    public boolean isPhoneRegistered(String phone) { return service.isPhoneRegistered(phone); }
    public boolean isEmailRegistered(String email) { return service.isEmailRegistered(email); }
}
