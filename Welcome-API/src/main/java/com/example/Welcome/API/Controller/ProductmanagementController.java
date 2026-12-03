package com.example.Welcome.API.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class ProductmanagementController {

    @GetMapping("/products")
    public String products() {
        return "Display all products";
    }

    @GetMapping("/products/{id}")
    public int num(@PathVariable int id) {
        return id;
    }

    @PostMapping("/products")
    public String calling() {
        return "Laptop added successfully";
    }

    @PutMapping("/products/{id}")
    public String prod(@PathVariable int id) {
        return "Product updated: " + id;
    }

    @DeleteMapping("/products/{id}")
    public String pro(@PathVariable int id) {
        return "Product deleted: " + id;
    }
}