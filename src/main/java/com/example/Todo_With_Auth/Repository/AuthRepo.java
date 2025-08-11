package com.example.Todo_With_Auth.Repository;

import com.example.Todo_With_Auth.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthRepo extends JpaRepository<User,Long> {


    Boolean  existsByUsername(String username);
    Boolean  existsByEmail(String email);
}
