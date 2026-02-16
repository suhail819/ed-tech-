package com.edtech.platform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class EdTechPlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(EdTechPlatformApplication.class, args);
        System.out.println("EdTech Platform started successfully!");
    }
}
