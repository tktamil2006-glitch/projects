package com.example.Name.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController 
public class BackendController {
    @PostMapping("/api/students")
    public String calling(){
        return "Tamilselvi";
    }
    @GetMapping("/api/students")
    public int leapyear(){
        return 2028;
    }
    @GetMapping("/api/students/{id}")
    public int num(@PathVariable int id){
        return id;
    }
    @PutMapping("/api/students/{id}")
    public int age(@PathVariable int id){
        return id;
    }
    @DeleteMapping ("/api/students/{id}")
    public int year(@PathVariable int id){
        return id;
    }
}
