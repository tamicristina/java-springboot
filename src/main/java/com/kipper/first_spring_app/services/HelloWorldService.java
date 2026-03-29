package com.kipper.first_spring_app.services;
import org.springframework.stereotype.Service;
// a notação service vai indicar ao spring que é uma classe de service e está sendo gerenciada pelo spring
@Service
public class HelloWorldService {
    public String helloWorld(String name){
        return "Hello Video" + name;
    }
}
