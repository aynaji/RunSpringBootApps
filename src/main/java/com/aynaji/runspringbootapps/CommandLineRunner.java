package com.aynaji.runspringbootapps;

import org.springframework.context.annotation.Configuration;

@Configuration
public class CommandLineRunner implements org.springframework.boot.CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Hello World");
    }
}
