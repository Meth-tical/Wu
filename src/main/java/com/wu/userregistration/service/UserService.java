package com.wu.userregistration.service;

import com.wu.userregistration.model.User;
import com.wu.userregistration.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // marks class as a Spring service (business logic, managed by Spring container)
public class UserService {

    @Autowired // implements UserRepository dependency (Dependency Injection)
    private UserRepository userRepository; // encapsulation - this field will be available only inside UserService class

    // User registration
    public User registerUser(User user) {
        if (userRepository.existsByLogin(user.getLogin())) {
            throw new RuntimeException("User already exists");
        }
        return userRepository.save(user);
    }

    // Getting Users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Getting User by ID
    public Optional<User>  getUserById(Long id) {
        return userRepository.findById(id);
    }

    // User update (admin only)
    public User updateUser(Long id, User userDetails) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setLogin(userDetails.getLogin());
        user.setPassword(userDetails.getPassword());
        user.setIsAdmin(userDetails.getIsAdmin());

        return userRepository.save(user);
    }

    // User delete (admin only)
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        userRepository.delete(user);
    }

    //User authentication (simple check)
    public boolean authenticate(String login, String password) {
        Optional<User> user = userRepository.findByLogin(login);
        return user.isPresent() && user.get().getPassword().equals(password);
    }
}