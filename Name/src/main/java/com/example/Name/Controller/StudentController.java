package com.example.Name.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
@RequestMapping ("/student")
@RestController 
public class StudentController {
    @PutMapping("/name")
    public String calling(){
        return "Tamil";
    }
    //path variable
    @PostMapping("/leapyear/{year}")
    public int leap(@PathVariable int year){
        return year;
    }
    @PostMapping("/leapyear")
    public int leapyear(){
        return 2027;
    }
    @DeleteMapping ("/name")
    public int year(){
        return 234;
    }
    
}
