package com.example.Welcome.API.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class FoodController {

    @GetMapping("/foods")
    public String foods() {
        return "Display all food items";
    }

    @GetMapping("/foods/{id}")
    public int foodById(@PathVariable int id) {
        return id;
    }

    @GetMapping("/foods/category/{name}")
    public String category(@PathVariable String name) {
    return "Food Category: " + name;
}

    @PostMapping("/foods")
    public String add() {
        return "Food item added successfully";
    }

    @PutMapping("/foods/{id}")
    public String update(@PathVariable int id) {
        return "Food details updated: " + id;
    }

    @DeleteMapping("/foods/{id}")
    public String delete(@PathVariable int id) {
        return "Food item deleted: " + id;
    }
}