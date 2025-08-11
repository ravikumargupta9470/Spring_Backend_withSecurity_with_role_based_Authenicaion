package com.example.Todo_With_Auth.Controller;



import com.example.Todo_With_Auth.DTO.Tododto;
import com.example.Todo_With_Auth.Entity.Todo;
import com.example.Todo_With_Auth.Service.Impl.ServicesImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Controller {
    @Autowired
    ServicesImp serv;

@PreAuthorize("hasAnyRole('admin','user')")
    @GetMapping("/")
    public String Home()
    {

        return "Hello from server";
    }
//
    @PreAuthorize("hasRole('admin')")
    @PostMapping("/save")
    public ResponseEntity<?> SaveNewData(@RequestBody Tododto tododto)
    {

        return serv.addTodo(tododto);

    }
    @PreAuthorize("hasAnyRole('admin','user')")
    @GetMapping("/all")
    public ResponseEntity<?> getData()
    {
return serv.getAll();

    }
    @PreAuthorize("hasRole('admin')")
    @GetMapping("/delete/{id}")
    public ResponseEntity<?> Deletebyid(@PathVariable Long id)
    {
  return serv.DeleteData(id);

    }
@PostMapping("/update/{id}")
    public ResponseEntity<?> UpadateData(@RequestBody Tododto todo,@PathVariable Long id)
{
    return serv.UpdateById(todo,id);
}

    @PreAuthorize("hasRole('admin')")
    @GetMapping("getbyid/{id}")
    public ResponseEntity<?>  SearchByID(@PathVariable Long id)
    {
  return serv.GetById(id);
    }
}

