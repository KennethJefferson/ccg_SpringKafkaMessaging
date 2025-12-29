package com.example.kafkaesque;

import com.example.kafkaesque.config.KafkaTopicConfig;
import com.example.kafkaesque.domain.DogAdoptionRequest;
import com.example.kafkaesque.producer.DogAdoptionProducer;
import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import org.springframework.kafka.test.EmbeddedKafkaBroker;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.kafka.test.utils.KafkaTestUtils;
import org.springframework.test.annotation.DirtiesContext;

import java.time.Duration;
import java.util.Collections;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests for Kafka producer and consumer functionality.
 *
 * Uses embedded Kafka broker for isolated testing.
 */
@SpringBootTest
@DirtiesContext
@EmbeddedKafka(
        partitions = 1,
        topics = {KafkaTopicConfig.DOG_ADOPTION_REQUEST_TOPIC},
        brokerProperties = {
                "listeners=PLAINTEXT://localhost:9093",
                "port=9093"
        }
)
class KafkaProducerConsumerTest {

    @Autowired
    private EmbeddedKafkaBroker embeddedKafka;

    @Autowired
    private DogAdoptionProducer producer;

    @Test
    void testProducerSendsMessage() {
        // Create a test consumer
        Map<String, Object> consumerProps = KafkaTestUtils.consumerProps(
                "test-group",
                "true",
                embeddedKafka
        );
        consumerProps.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");

        JsonDeserializer<DogAdoptionRequest> deserializer =
                new JsonDeserializer<>(DogAdoptionRequest.class);
        deserializer.addTrustedPackages("*");

        ConsumerFactory<String, DogAdoptionRequest> cf =
                new DefaultKafkaConsumerFactory<>(
                        consumerProps,
                        new StringDeserializer(),
                        deserializer
                );

        Consumer<String, DogAdoptionRequest> consumer = cf.createConsumer();
        consumer.subscribe(Collections.singletonList(KafkaTopicConfig.DOG_ADOPTION_REQUEST_TOPIC));

        // Send a message
        DogAdoptionRequest request = new DogAdoptionRequest(42, "Max");
        producer.send(request);

        // Verify the message was received
        ConsumerRecords<String, DogAdoptionRequest> records =
                consumer.poll(Duration.ofSeconds(10));

        assertThat(records.count()).isGreaterThan(0);

        DogAdoptionRequest received = records.iterator().next().value();
        assertThat(received.dogId()).isEqualTo(42);
        assertThat(received.dogName()).isEqualTo("Max");

        consumer.close();
    }
}
