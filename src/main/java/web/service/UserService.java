package web.service;

import web.model.User;

import java.util.List;

public interface UserService {
    List<User> getAllUsers();
    User getUserById(Long id);
    User getUserByEmail(String email);
    User getUserByUsername(String username);
    void createOrUpdateUser(User user);
    User deleteUser(Long id);
}
