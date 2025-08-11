package com.example.Todo_With_Auth.Service;

import com.example.Todo_With_Auth.DTO.RegisterDto;
import com.example.Todo_With_Auth.Entity.LoginDTO;

public interface AuthService {

    String RegisterUser(RegisterDto registerDto);
    String LoginMethod(LoginDTO loginDTO);
}
