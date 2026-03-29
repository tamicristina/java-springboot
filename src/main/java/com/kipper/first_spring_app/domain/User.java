package com.kipper.first_spring_app.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor //constrói o constutor da classe
public class User {
    private String name;
    private String email;
}
