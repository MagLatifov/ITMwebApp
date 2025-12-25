package web.repository;

import web.model.User;
import java.util.List;

public interface UserRepository {
    List<User> getAllUsers();
    User getUserById(Long id);
    void saveUser(User user);
    void updateUser(User user);
    User getUserByEmail(String email);
    User getUserByUsername(String username);
    void deleteUser(Long id);
    void flush();
}
