package com.project.Eum;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class Eum {
    public static void main(String[] args) {
        SpringApplication.run(Eum.class, args);
    }
}
