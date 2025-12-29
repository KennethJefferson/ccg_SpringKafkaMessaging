package com.example.kafkaesque.config;

/**
 * Constants for Kafka topic names.
 *
 * Using a shared constant ensures producer and consumer
 * always reference the same topic.
 */
public final class KafkaTopicConfig {

    /**
     * Topic name for dog adoption requests.
     *
     * Both producer and consumer reference this constant to ensure
     * they're communicating through the same topic.
     */
    public static final String DOG_ADOPTION_REQUEST_TOPIC = "dog-adoption-request";

    /**
     * Consumer group ID for dog adoption processing.
     *
     * A group ID in Kafka is an exclusive consumer group.
     * Messages that are in a group won't be duplicated
     * across different partitions to consumers in the same group.
     */
    public static final String CONSUMER_GROUP_ID = "my-group";

    private KafkaTopicConfig() {
        // Prevent instantiation
    }
}
