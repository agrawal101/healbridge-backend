package com.healbridge;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HealBridgeApplication {
    public static void main(String[] args) {

        System.out.println("Hello, World!");
        System.out.println("Started by thread: " + Thread.currentThread().getName());
        SpringApplication.run(HealBridgeApplication.class, args);
    }
}