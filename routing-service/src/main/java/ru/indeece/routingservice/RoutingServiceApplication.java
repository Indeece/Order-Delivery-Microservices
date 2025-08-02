package ru.indeece.routingservice;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RoutingServiceApplication {

    public static void main(String[] args) {
        Dotenv dotenv = Dotenv.load();
        System.setProperty("GRAPHOPPER_API_KEY", dotenv.get("GRAPHOPPER_API_KEY"));
        System.setProperty("STORAGE_LATITUDE", dotenv.get("STORAGE_LATITUDE"));
        System.setProperty("STORAGE_LONGITUDE", dotenv.get("STORAGE_LONGITUDE"));
        SpringApplication.run(RoutingServiceApplication.class, args);
    }

}
