package com.example.Welcome.API.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentttController {

    @GetMapping("/students")
    public String getAllStudents() {
        return "Displaying all students";
    }

    @GetMapping("/students/{id}")
    public String getStudent(@PathVariable int id) {
        return "Student ID: " + id;
    }

    @PostMapping("/students")
    public String addStudent(@RequestBody String student) {
        return "Student added successfully: " + student;
    }

    @PutMapping("/students/{id}")
    public String updateStudent(@PathVariable int id,
                                @RequestBody String student) {
        return "Student " + id + " updated successfully: " + student;
    }

    @DeleteMapping("/students/{id}")
    public String deleteStudent(@PathVariable int id) {
        return "Student " + id + " deleted successfully";
    }
}
