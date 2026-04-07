package org.jamel.roads;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
@EnableCaching
public class RoadsServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(RoadsServiceApplication.class, args);
    }

}
