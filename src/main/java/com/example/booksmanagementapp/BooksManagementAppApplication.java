package com.example.booksmanagementapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class BooksManagementAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(BooksManagementAppApplication.class, args);
    }

}
