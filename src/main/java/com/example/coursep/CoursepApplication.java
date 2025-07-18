package com.example.coursep;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class CoursepApplication {

    public static void main(String[] args) {
        SpringApplication.run(CoursepApplication.class, args);
    }

}
