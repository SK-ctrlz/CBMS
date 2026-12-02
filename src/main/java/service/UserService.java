package service;

import model.User;
import repository.UserRepository;

import java.util.List;

public class UserService {

    private final UserRepository repository;

    public UserService() {
        this.repository = new UserRepository();
    }

    public boolean addUser(User user) {
        return repository.addUser(user);
    }

    public List<User> getAllUsers() {
        return repository.getAllUsers();
    }

    public boolean updateUser(User user) {
        return repository.updateUser(user);
    }

    public boolean deleteUser(int userId) {
        return repository.deleteUser(userId);
    }

    public boolean isPhoneRegistered(String phone) {
        return repository.isPhoneRegistered(phone);
    }

    public boolean isEmailRegistered(String email) {
        return repository.isEmailRegistered(email);
    }
}
