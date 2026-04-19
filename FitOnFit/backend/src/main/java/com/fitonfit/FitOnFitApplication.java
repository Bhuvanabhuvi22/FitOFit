package com.fitonfit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FitOnFitApplication {
    public static void main(String[] args) {
        SpringApplication.run(FitOnFitApplication.class, args);
        System.out.println("FitOnFit Application Started!");
        System.out.println("Backend running on: http://localhost:8080");
    }
}