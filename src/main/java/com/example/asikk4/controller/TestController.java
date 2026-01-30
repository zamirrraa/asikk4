package com.example.asikk4.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class controller {

    @GetMapping("/oop")
    public String hello() {
        return "Привет, это твой Spring Boot API!";
    }
}
