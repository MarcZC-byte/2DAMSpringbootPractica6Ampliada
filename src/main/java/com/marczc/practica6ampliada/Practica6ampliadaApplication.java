package com.marczc.practica6ampliada;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Practica6ampliadaApplication {

    public static void main(String[] args) {
        SpringApplication.run(Practica6ampliadaApplication.class, args);
    }

    @Bean
    public CommandLineRunner run (Test tfRunner){
        return  args -> {
            tfRunner.ejecutar();
        };
    }
}
