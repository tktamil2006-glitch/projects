package com.example.Welcome.API.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/college")
public class CollegeController {

    @GetMapping
    public String college() {
        return "Mother Theresa Institute of Engineering and Technology";
    }

    @GetMapping("/department")
    public String department() {
        return "AI & DS";
    }

    @GetMapping("/course")
    public String course() {
        return "B.Tech in Artificial Intelligence and Data Science";
    }
}