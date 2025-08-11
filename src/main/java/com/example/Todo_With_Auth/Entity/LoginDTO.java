package com.example.Todo_With_Auth.Entity;


import lombok.Data;

@Data
public class LoginDTO {
    private String usernameOremail;
    private String password;
}
