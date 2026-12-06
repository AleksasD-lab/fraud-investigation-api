package com.example.fraud;

import org.springframework.boot.SpringApplication;

public class TestFraudInvestigationApiApplication {

    public static void main(String[] args) {
        SpringApplication.from(FraudInvestigationApiApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
