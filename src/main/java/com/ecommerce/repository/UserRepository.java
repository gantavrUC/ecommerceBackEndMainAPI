package com.ecommerce.repository;

import com.ecommerce.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Used during login
    Optional<User> findByUsernameAndDeletedFalse(String username);

    // Used to prevent duplicate usernames
    boolean existsByUsername(String username);
}



//Why this is smart
//You’re using soft delete
//Deleted users:
//cannot log in
//still exist in DB for audit

//
//AndDeletedFalse
//Adds condition: deleted = false
//Requires boolean deleted field in User.