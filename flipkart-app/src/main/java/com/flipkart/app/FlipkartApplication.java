package com.flipkart.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for Flipkart Lite Phase 1 Modular Monolith.
 * Scans com.flipkart so shared beans from common-library are registered automatically.
 */
@SpringBootApplication(scanBasePackages = "com.flipkart")
public class FlipkartApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlipkartApplication.class, args);
    }
}
