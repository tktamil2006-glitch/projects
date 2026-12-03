package com.example.demo.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;



@RestController 
public class StudentController {
    @GetMapping("/hello")
    
    public String calling(){
        return "Hello World";
    }
}
