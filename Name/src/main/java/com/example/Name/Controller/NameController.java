package com.example.Name.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
@RestController 
public class NameController {
    @PutMapping("/name")
    public String calling(){
        return "Tamilselvi";
    }
    @PostMapping("/leapyear")
    public int leapyear(){
        return 2028;
    }
    @DeleteMapping ("/name")
    public int year(){
        return 234;
    }
    
}
