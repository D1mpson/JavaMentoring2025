package com.game.spring.service;

import com.game.spring.model.User;
import com.game.spring.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Transactional
    public void save(User user) {
        if (user.getAge() > 0 && !user.getEmail().isEmpty()) userRepository.saveUser(user);
        else System.out.println("Вік або пошта вказані не вірно");
    }

    @Transactional
    public void delete(User user) {
        userRepository.deleteUser(user.getId());
    }

    @Transactional
    public void update(User user) {
        if (user.getAge() > 0 && !user.getEmail().isEmpty()) userRepository.updateUser(user);
        else System.out.println("Вік або пошта вказані не вірно");
    }

    @Transactional(readOnly = true)
    public User findById(Long id) {
        return userRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Transactional
    public void saveMultipleUsers(List<User> users) {
        for (User user : users) {
            userRepository.saveUser(user);
            // Що станеться якщо тут виникне помилка?
            if (user.getName().equals("ERROR")) {
                throw new RuntimeException("Test rollback!");
            }
        }
    }

    @Transactional
    public void transferUsersBetweenCategories(Long userId, String newCategory) {
        // Видалити з старої категорії
        userRepository.removeFromCategory(userId);

        // Щось пішло не так...
        if (newCategory.equals("INVALID")) {
            throw new RuntimeException("Invalid category!");
        }

        // Додати в нову категорію
        userRepository.addToCategory(userId, newCategory);
    }
}
