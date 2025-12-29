package com.example.kafkaesque;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application for Kafka Messaging Demo.
 *
 * This application demonstrates:
 * - Kafka producer using KafkaTemplate
 * - Kafka consumer using @KafkaListener
 * - JSON serialization/deserialization for domain objects
 *
 * Based on Enterprise Java - Spring Boot Fundamentals course.
 */
@SpringBootApplication
public class KafkaesqueApplication {

    public static void main(String[] args) {
        SpringApplication.run(KafkaesqueApplication.class, args);
    }

}
