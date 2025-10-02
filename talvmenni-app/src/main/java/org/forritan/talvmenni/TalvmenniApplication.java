package org.forritan.talvmenni;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Talvmenni Chess Engine - Spring Boot Application
 * 
 * Modernized version of the distributed chess engine using:
 * - Spring Boot 3.4.x
 * - Spring Modulith for modular architecture
 * - Java 25 with virtual threads
 */
@SpringBootApplication
public class TalvmenniApplication {

    public static final String NAME = "Talvmenni";
    public static final String VERSION = "2.0.0-SNAPSHOT";

    public static void main(String[] args) {
        SpringApplication.run(TalvmenniApplication.class, args);
    }
}
