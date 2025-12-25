package web.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import web.exception.UserDeletionException;
import web.model.User;
import web.repository.UserRepository;

import javax.persistence.EntityNotFoundException;
import javax.persistence.PersistenceException;
import java.util.List;
import java.util.Objects;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    @Override
    public List<User> getAllUsers() {
        return userRepository.getAllUsers();
    }

    @Transactional(readOnly = true)
    @Override
    public User getUserById(Long id) {
        return userRepository.getUserById(id);
    }

    @Transactional(readOnly = true)
    @Override
    public User getUserByEmail(String email) {
        return null;
    }

    @Transactional(readOnly = true)
    @Override
    public User getUserByUsername(String username) {
        return null;
    }

    @Transactional
    @Override
    public void createOrUpdateUser(User user) {
        Long id = user.getId();
        if (id == null || id == 0) {
            userRepository.saveUser(user);
        } else {
            userRepository.updateUser(user);
        }
    }

    @Transactional
    @Override
    public User deleteUser(Long id) {
        User user = userRepository.getUserById(id);
        try {
            if (user == null) {
                throw new EntityNotFoundException("Пользователь с ID: " + id + " не найден.");
            }
            userRepository.deleteUser(id);
            userRepository.flush();
        } catch (PersistenceException e) {
            throw new UserDeletionException("Пользователь с ID: " + id + " связан с другими таблицами.");
        }
        return user;
    }
}
