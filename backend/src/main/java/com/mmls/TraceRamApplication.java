package com.mmls;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class TraceRamApplication {

    public static void main(String[] args) {
        SpringApplication.run(TraceRamApplication.class, args);
    }
}
