package com.example.Todo_With_Auth.DTO;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Tododto {

    private Long id ;
    private String title;
    private String description;
    private Boolean completed;
}
