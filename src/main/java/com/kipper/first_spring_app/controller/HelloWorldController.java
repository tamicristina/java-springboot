package com.kipper.first_spring_app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/hello-world")

public class HelloWorldController {
    @GetMapping
    public String helloWorld(){
    return "Hello World";
    }
}

