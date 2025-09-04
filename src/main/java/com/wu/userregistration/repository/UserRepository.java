package com.wu.userregistration.repository;

import com.wu.userregistration.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository // marks that this is a Spring repository
public interface UserRepository extends JpaRepository<User, Long> { // inherits all CRUD methods: save (), findAll(); findById(), delete()

    // Find User by Login
    Optional<User> findByLogin(String login); // Spring automatically implements SQL query SELECT * FROM users WHERE login = ?

    // User exists by Login check
    boolean existsByLogin(String login); // checking that user exists
}