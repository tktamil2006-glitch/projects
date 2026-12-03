package com.example.Welcome.API.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class EmployeeControllerrr {

    @GetMapping("/employees")
    public String employees() {
        return "Display all employees";
    }

    @GetMapping("/employees/{id}")
    public int num(@PathVariable int id) {
        return id;
    }

    @PostMapping("/employees")
    public String add() {
        return "Employee added successfully";
    }

    @PutMapping("/employees/{id}")
    public String update(@PathVariable int id) {
        return "Employee salary updated: " + id;
    }

    @DeleteMapping("/employees/{id}")
    public String delete(@PathVariable int id) {
        return "Employee deleted: " + id;
    }
}