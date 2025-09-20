package com.aynaji.runspringbootapps.withoutweb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RunSpringBootAppsApplicationWithoutWeb {

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(RunSpringBootAppsApplicationWithoutWeb.class);
        app.setWebApplicationType(WebApplicationType.NONE); // no web server
        app.run(args);

        // OPTIONAL: exit after a one-shot job finishes
        // System.exit(0);
    }

}
