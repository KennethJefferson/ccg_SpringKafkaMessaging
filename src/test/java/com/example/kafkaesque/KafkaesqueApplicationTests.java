package com.example.kafkaesque;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.annotation.DirtiesContext;

/**
 * Integration tests for the Kafka messaging application.
 *
 * Uses @EmbeddedKafka to provide an in-memory Kafka broker
 * for testing without requiring Docker.
 */
@SpringBootTest
@DirtiesContext
@EmbeddedKafka(
        partitions = 1,
        brokerProperties = {
                "listeners=PLAINTEXT://localhost:9092",
                "port=9092"
        }
)
class KafkaesqueApplicationTests {

    @Test
    void contextLoads() {
        // Verify Spring context loads with Kafka configuration
    }

}
