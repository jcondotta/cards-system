package com.jcondotta.cards.request;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication(scanBasePackages = "com.jcondotta.cards")
@ConfigurationPropertiesScan(basePackages = "com.jcondotta.cards")
public class CardsRequestServiceMain {

    public static void main(String[] args) {
        SpringApplication.run(CardsRequestServiceMain.class, args);
    }
}