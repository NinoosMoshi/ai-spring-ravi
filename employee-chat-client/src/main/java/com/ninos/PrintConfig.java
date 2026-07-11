package com.ninos;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class PrintConfig implements CommandLineRunner {

//    @Value("${spring.ai.chat.options.model}")
    @Value("${spring.ai.ollama.chat.model}")
    private String model;

    @Override
    public void run(String... args) {
        System.out.println("=================================");
        System.out.println("MODEL = " + model);
        System.out.println("=================================");
    }
}