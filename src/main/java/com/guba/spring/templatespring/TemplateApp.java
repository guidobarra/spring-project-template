package com.guba.spring.templatespring;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TemplateApp {

    private static final Logger LOGGER = LoggerFactory.getLogger(TemplateApp.class);

    public static void main(String[] args) {
        LOGGER.debug("Startup app java spring template");
        SpringApplication.run(TemplateApp.class, args);
    }
}
