package com.biblioteca;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


//Isso obriga o Spring a carregar Controller, config, seucurity e etc..
@SpringBootApplication(scanBasePackages = "com.biblioteca")
public class BibliotecaApplication {
    public static void main(String[] args) {
        SpringApplication.run(BibliotecaApplication.class, args);
    }
}
