package com.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LibraryApp {
    public static void main(String[] args) throws Exception {
        System.out.println("-----Library Book Management-----");
        SpringApplication.run(LibraryApp.class, args);
    }
}