package com.easy.javaarchitecturelearning;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class JavaArchitectureLearningApplication {

    public static void main(String[] args) {
        log.info("app start >>>");
        long start = System.currentTimeMillis();
        SpringApplication.run(JavaArchitectureLearningApplication.class, args);
        log.info("app start end, use times:{}", System.currentTimeMillis() - start);
    }
}
