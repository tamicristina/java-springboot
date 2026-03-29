package com.kipper.first_spring_app.controller;

import com.kipper.first_spring_app.domain.User;
import com.kipper.first_spring_app.services.HelloWorldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/hello-world")

public class HelloWorldController {

    // a notação autowired vai indicar ao spring que a dependência HelloWorldService precisa ser injetada na classe
    @Autowired
    private HelloWorldService helloWorldService;

    @GetMapping
    public String helloWorld(){

        return helloWorldService.helloWorld("Tamires");
    }

    //a notação request body indica o parâmetro que esse post vai receber
    @PostMapping("/{id}") //recebe uma variável
    public String helloWorldPost(@PathVariable("id") String id, @RequestParam(value = "filter", defaultValue = "nenhum") String filter,  @RequestBody User body){
        return "Hello World Post " + body.getName() + " " + id + " " + filter;
    }
}

