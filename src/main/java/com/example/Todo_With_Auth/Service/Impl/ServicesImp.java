package com.example.Todo_With_Auth.Service.Impl;

import com.example.Todo_With_Auth.DTO.Tododto;
import com.example.Todo_With_Auth.Entity.Todo;
import com.example.Todo_With_Auth.Repository.TodoRepository;
import com.example.Todo_With_Auth.Service.Services;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class ServicesImp implements Services {
    @Autowired
    TodoRepository todorepo;
    @Autowired
    ModelMapper modelMapper;
    @Override

    public ResponseEntity<?> addTodo(Tododto tododto) {

        Todo todo=new Todo();


        todo.setTitle(tododto.getTitle());
        todo.setDescription(tododto.getDescription());
        todo.setCompleted(tododto.getCompleted());

        Todo SavedData=new Todo();
         SavedData= todorepo.save(todo);
      Tododto newdto=new Tododto();

      newdto.setTitle(SavedData.getTitle());
      newdto.setDescription(SavedData.getDescription());
      newdto.setCompleted(SavedData.getCompleted());

        return new ResponseEntity<>(newdto, HttpStatus.OK);
    }

    @Override
    public  ResponseEntity<?>getAll() {
        List<Todo> todo=todorepo.findAll();

        return new ResponseEntity<>(todo.stream().map((tod)-> modelMapper.map(tod,Tododto.class))
                .collect(Collectors.toList()),HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> DeleteData(Long id) {

        Optional<Todo> todo = todorepo.findById(id);

        if (todo.isPresent()) {
            Tododto dto = modelMapper.map(todo.get(), Tododto.class); // map before deletion
            todorepo.deleteById(id); // then delete
            return ResponseEntity.ok(dto);
        } else {
            return new ResponseEntity<>("Data Not Found",HttpStatus.BAD_REQUEST);
        }


    }

    @Override
    public ResponseEntity<?> UpdateById(Tododto tododto,Long id) {

        Todo todo = todorepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found with id: " + id));

        todo.setTitle(tododto.getTitle());
        todo.setDescription(tododto.getDescription());
        todo.setCompleted(tododto.getCompleted());

        Todo updated = todorepo.save(todo);

        return ResponseEntity.ok( modelMapper.map(updated, Tododto.class));

    }

    @Override
    public ResponseEntity<?> GetById(Long id) {

        Optional<Todo> todo=todorepo.findById(id);
        if(todo.isPresent())
        {
            return ResponseEntity.ok( modelMapper.map(todo.get(),Tododto.class));
        }
        else {
            return new ResponseEntity<>("Data is not found",HttpStatus.BAD_REQUEST);
        }
    }
}
