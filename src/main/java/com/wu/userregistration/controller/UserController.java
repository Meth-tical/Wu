package com.wu.userregistration.controller;

import com.wu.userregistration.model.User;
import com.wu.userregistration.repository.UserRepository;
import com.wu.userregistration.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController // REST API controller (returns JSON)
@RequestMapping("/api/users") // common path for all methods
public class UserController {

    @Autowired // deploying UserService
    private UserService userService;

    // New User registration
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody User user) {
        try {
            User registeredUser = userService.registerUser(user);
            return ResponseEntity.ok(registeredUser);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Getting all Users (admin only)
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Getting User by ID
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        Optional<User> user = userService.getUserById(id);
        return user.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // User update (admin only)
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @Valid @RequestBody User userDetails) { // @PathVariable extracts parameter from URL; @RequestBody transforms JSON to User object, @Valid turns on validation
        try {
            User updatedUser = userService.updateUser(id, userDetails);
            return ResponseEntity.ok(updatedUser);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // User delete (admin only)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Simple authentication
    @PostMapping("/authenticate")
    public ResponseEntity<?> authenticateUser(@RequestParam String login, @RequestParam String password) {
        boolean isAuthenticated = userService.authenticate(login, password);
        if (isAuthenticated) {
            return ResponseEntity.ok("Authenticated");
        } else {
            return ResponseEntity.badRequest().body("Invalid login or password");
        }
    }
}