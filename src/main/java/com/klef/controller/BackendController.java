package com.klef.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BackendController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello,Spring Boot!";
    }

    @GetMapping("/greet")
    public String greet() {
        return "Welcome to the Spring Boot app!";
    }

    @GetMapping("/bye")
    public String bye() {
        return "Goodbye!";
    }
}
