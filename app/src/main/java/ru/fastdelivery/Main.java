package ru.fastdelivery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

/**
 * Класс запускающий приложение
 */
@SpringBootApplication(scanBasePackages = {"ru.fastdelivery"})
@ConfigurationPropertiesScan(value = {"ru.fastdelivery.properties"})
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }
}