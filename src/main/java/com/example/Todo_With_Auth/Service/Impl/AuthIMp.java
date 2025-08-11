package com.example.Todo_With_Auth.Service.Impl;

import com.example.Todo_With_Auth.DTO.RegisterDto;
import com.example.Todo_With_Auth.Entity.LoginDTO;
import com.example.Todo_With_Auth.Entity.Role;
import com.example.Todo_With_Auth.Entity.User;
import com.example.Todo_With_Auth.Exceptions.TodoAuthExc;
import com.example.Todo_With_Auth.Repository.AuthRepo;
import com.example.Todo_With_Auth.Repository.RoleRepository;
import com.example.Todo_With_Auth.Repository.UserRepository;
import com.example.Todo_With_Auth.Service.AuthService;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@AllArgsConstructor

public class AuthIMp implements AuthService {
@Autowired
    private UserRepository user;
@Autowired
    private AuthRepo authRepo;
@Autowired
    private RoleRepository roleRepository;
@Autowired
private AuthenticationManager authenticationManager;
@Autowired


    @Override
    public String RegisterUser(RegisterDto registerDto) {

        System.out.println(registerDto.getUsername());
        System.out.println(registerDto.getEmail());
        // Check username
        if (authRepo.existsByUsername(registerDto.getUsername())) {
            throw new TodoAuthExc(HttpStatus.BAD_REQUEST, "User already exists");
        }

        // Check email
        if (authRepo.existsByEmail(registerDto.getEmail())) {
            throw new TodoAuthExc(HttpStatus.BAD_REQUEST, "Email already exists");
        }

        // Create new user

        User user3 = new User();
        user3.setName(registerDto.getName());
        user3.setUsername(registerDto.getUsername());
        user3.setEmail(registerDto.getEmail());


        user3.setPassword(registerDto.getPassword());


        // Fetch role from DB
        Role userRole = roleRepository.findByName("user")
                .orElseThrow(() -> new TodoAuthExc(HttpStatus.BAD_REQUEST, "Role not found"));

        // Assign roles
        Set<Role> roleSet = new HashSet<>();
        roleSet.add(userRole);
        user3.setRoles(roleSet);

        // Save to DB
        user.save(user3);

        return "User registered successfully";
    }

    @Override
    public String LoginMethod(LoginDTO loginDTO) {


        Authentication authentication= authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(

        loginDTO.getUsernameOremail(),
      loginDTO.getPassword()
));
        SecurityContextHolder.getContext().setAuthentication(authentication);

        return "Login successful";
    }
}
