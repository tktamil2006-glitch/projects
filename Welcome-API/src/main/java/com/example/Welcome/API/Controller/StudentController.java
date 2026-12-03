package com.example.Welcome.API.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class StudentController {

    @GetMapping("/student")
    public String student() {
        return "Student Name: Tamilselvi, Department: AI & DS, Course: B.Tech";
    }

    @GetMapping("/student/name")
    public String name() {
        return "Tamilselvi";
    }

    @GetMapping("/student/department")
    public String department() {
        return "AI & DS";
    }
}
