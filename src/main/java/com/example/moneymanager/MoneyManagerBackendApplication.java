package com.example.moneymanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.example.moneymanager")
public class MoneyManagerBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(MoneyManagerBackendApplication.class, args);
    }
}
