package com.kipper.first_spring_app.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// a notação configuration indica ao spring que ele deve usar essa clase como base para configuração
@Configuration
public class HelloConfiguration {
    @Bean
    public Transport myService(){
        return new Car();
    }
}
