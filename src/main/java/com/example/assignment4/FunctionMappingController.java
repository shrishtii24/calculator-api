package com.example.assignment4;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunctionMappingController {

    @GetMapping("/message")
    public String getMessage() {
        return "Welcome to Spring Boot";
    }

    @GetMapping("/number")
    public Integer getNumber() {
        return 100;
    }

    @GetMapping("/status")
    public Boolean getStatus() {
        return true;
    }

    @GetMapping("/grade")
    public Character getGrade() {
        return 'A';
    }
}