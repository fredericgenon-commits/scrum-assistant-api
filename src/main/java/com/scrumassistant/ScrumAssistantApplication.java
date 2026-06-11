package com.scrumassistant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ScrumAssistantApplication {

    public static void main(String[] args) {
        SpringApplication.run(ScrumAssistantApplication.class, args);
    }
}
