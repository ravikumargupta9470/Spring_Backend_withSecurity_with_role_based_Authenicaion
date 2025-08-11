package com.example.Todo_With_Auth.Controller;


import com.example.Todo_With_Auth.DTO.RegisterDto;
import com.example.Todo_With_Auth.Entity.LoginDTO;
import com.example.Todo_With_Auth.Service.Impl.AuthIMp;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor

public class AuthController {
@Autowired
private AuthIMp authi;
    @PostMapping("/auth/register")
    public ResponseEntity<?>register(@RequestBody RegisterDto registerDto)

    {

        String mess= authi.RegisterUser(registerDto);

        return new ResponseEntity<>(mess,HttpStatus.OK);
    }
    @PostMapping("/auth/login")
    public ResponseEntity<?>Loginuser(@RequestBody LoginDTO loginDTO)
    {
       String mess= authi.LoginMethod(loginDTO);
        return new ResponseEntity<>(mess,HttpStatus.OK);
    }
}
