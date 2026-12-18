package com.turisco.learning;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import java.util.Map;

@SpringBootApplication
@ComponentScan(basePackages = "com.turisco.learning")
public class App {
    public static void main(String[] args) {
        Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
        dotenv.entries().forEach(entry -> System.setProperty(entry.getKey(), entry.getValue()));

        SpringApplication app = new SpringApplication(App.class);
        // "prod" is used only when no profile is set (e.g. via --spring.profiles.active or SPRING_PROFILES_ACTIVE)
        app.setDefaultProperties(Map.of("spring.profiles.default", "prod"));
        app.run(args);
    }
}