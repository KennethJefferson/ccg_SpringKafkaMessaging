package com.example.kafkaesque.consumer;

import com.example.kafkaesque.config.KafkaTopicConfig;
import com.example.kafkaesque.domain.DogAdoptionRequest;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * Kafka consumer that listens for dog adoption requests.
 *
 * Uses @KafkaListener annotation to consume messages from Kafka topics.
 *
 * From the course:
 * "You've already seen this @EventListener annotation. Well, we're doing...
 * @EventListener lets you listen for Spring published events in the same JVM.
 * If you want to listen for Kafka events, you use @KafkaListener."
 *
 * Key configuration for @KafkaListener:
 * - topics: The Kafka topic(s) to listen to
 * - groupId: The consumer group identifier
 */
@Component
public class DogAdoptionConsumer {

    /**
     * Handles incoming dog adoption requests from Kafka.
     *
     * The @KafkaListener annotation:
     * - topics: Specifies which topic to consume from
     * - groupId: Identifies the consumer group
     *
     * From the course:
     * "A group ID in Kafka is an exclusive consumer group. If you say
     * you're a part of a group, then you won't get messages duplicated
     * to you across different partitions."
     *
     * @param request The deserialized DogAdoptionRequest from Kafka
     */
    @KafkaListener(
            topics = KafkaTopicConfig.DOG_ADOPTION_REQUEST_TOPIC,
            groupId = KafkaTopicConfig.CONSUMER_GROUP_ID
    )
    public void handleDogAdoptionRequest(DogAdoptionRequest request) {
        System.out.println("=".repeat(50));
        System.out.println("Received Dog Adoption Request!");
        System.out.println("Dog ID: " + request.dogId());
        System.out.println("Dog Name: " + request.dogName());
        System.out.println("=".repeat(50));

        // In a real application, you would:
        // - Save to database
        // - Send notification emails
        // - Update inventory systems
        // - Trigger workflow processes
        processAdoptionRequest(request);
    }

    /**
     * Process the adoption request.
     *
     * This simulates business logic that would run after receiving a message.
     *
     * @param request The adoption request to process
     */
    private void processAdoptionRequest(DogAdoptionRequest request) {
        System.out.println("Processing adoption for " + request.dogName() + "...");

        // Simulate some processing time
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Adoption request processed successfully!");
    }
}
