package com.example.Todo_With_Auth.Service;

import com.example.Todo_With_Auth.DTO.Tododto;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface Services {

   ResponseEntity<?> addTodo(Tododto tododto);
    ResponseEntity<?>getAll();
 ResponseEntity<?> DeleteData(Long id);
    ResponseEntity<?>UpdateById(Tododto todo, Long id);
 ResponseEntity<?> GetById(Long id);

}
