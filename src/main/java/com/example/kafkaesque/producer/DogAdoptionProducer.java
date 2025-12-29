package com.example.kafkaesque.producer;

import com.example.kafkaesque.config.KafkaTopicConfig;
import com.example.kafkaesque.domain.DogAdoptionRequest;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 * Kafka producer that sends dog adoption requests.
 *
 * Uses KafkaTemplate to send messages to Kafka topics.
 *
 * From the course:
 * "You're going to see this idiom a lot in Spring. You'll see different
 * template objects, or sometimes increasingly today you'll see clients.
 * The JDBC client or whatever."
 *
 * The KafkaTemplate pattern:
 * - Inject KafkaTemplate<KeyType, ValueType>
 * - Call kafkaTemplate.send(topic, payload)
 */
@Component
public class DogAdoptionProducer {

    private final KafkaTemplate<String, DogAdoptionRequest> kafkaTemplate;

    /**
     * Constructor injection of KafkaTemplate.
     *
     * The template is auto-configured by Spring Boot based on
     * the properties in application.properties.
     *
     * @param kafkaTemplate The configured Kafka template for sending messages
     */
    public DogAdoptionProducer(KafkaTemplate<String, DogAdoptionRequest> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    /**
     * Sends a dog adoption request when the application starts.
     *
     * This demonstrates the producer pattern - when the application runs,
     * it automatically sends a sample message to Kafka.
     *
     * The @EventListener(ApplicationReadyEvent.class) annotation ensures
     * this runs after Spring Boot has fully started and Kafka is ready.
     */
    @EventListener(ApplicationReadyEvent.class)
    public void sendInitialRequest() {
        // Create a sample dog adoption request
        var request = new DogAdoptionRequest(1, "Buddy");

        System.out.println("Sending dog adoption request: " + request);

        // Send to Kafka topic using the template
        kafkaTemplate.send(
                KafkaTopicConfig.DOG_ADOPTION_REQUEST_TOPIC,
                request
        );

        System.out.println("Message sent to topic: " + KafkaTopicConfig.DOG_ADOPTION_REQUEST_TOPIC);
    }

    /**
     * Public method to send adoption requests programmatically.
     *
     * This can be called from controllers, services, or tests
     * to send messages to Kafka.
     *
     * @param request The dog adoption request to send
     */
    public void send(DogAdoptionRequest request) {
        System.out.println("Sending: " + request);
        kafkaTemplate.send(KafkaTopicConfig.DOG_ADOPTION_REQUEST_TOPIC, request);
    }

    /**
     * Send with a specific key for partitioning.
     *
     * Kafka uses keys for:
     * - Ensuring messages with the same key go to the same partition
     * - Maintaining ordering for related messages
     *
     * @param key     The message key (used for partitioning)
     * @param request The dog adoption request to send
     */
    public void send(String key, DogAdoptionRequest request) {
        System.out.println("Sending with key [" + key + "]: " + request);
        kafkaTemplate.send(KafkaTopicConfig.DOG_ADOPTION_REQUEST_TOPIC, key, request);
    }
}
