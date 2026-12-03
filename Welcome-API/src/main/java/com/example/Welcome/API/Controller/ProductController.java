package com.example.Welcome.API.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class ProductController {

    @GetMapping("/product/search")
    public String search(@RequestParam String name) {
        return "Product Name: " + name;
    }
}
