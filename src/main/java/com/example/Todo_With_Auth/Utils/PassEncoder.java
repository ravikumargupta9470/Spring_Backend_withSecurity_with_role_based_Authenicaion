package com.example.Todo_With_Auth.Utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PassEncoder {
    public static void main(String[] args) {
        // Create PasswordEncoder instance
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        // Encode passwords
        System.out.println(passwordEncoder.encode("password"));
        System.out.println(passwordEncoder.encode("admin"));
    }
}
