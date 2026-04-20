package com.gueut;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * Point d'entrée de l'application Spring Boot
 */
@SpringBootApplication
@ComponentScan(basePackages = {"com.gueut"})
public class GueutGuiApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(GueutGuiApiApplication.class, args);
    }
}
