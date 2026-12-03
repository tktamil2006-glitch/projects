package com.example.Welcome.API.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class StudentControllerr {

    @GetMapping("/student/{id}")
    public String student(@PathVariable int id) {
        return "Student ID: " + id;
    }
}
