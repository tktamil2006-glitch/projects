package com.example.Welcome.API.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class WelcomeController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Spring Boot Development";
    }

    @GetMapping("/about")
    public String about() {
        return "My name is Tamilselvi. I am a B.Tech AI & DS student.";
    }
}
