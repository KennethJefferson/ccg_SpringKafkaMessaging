# Usage Guide - Spring Kafka Messaging

## Quick Start

### 1. Start Kafka Broker

```bash
cd docker
docker compose up -d
```

Wait for Kafka to be ready (sub-second with GraalVM native image).

### 2. Run the Application

```bash
mvn spring-boot:run
```

### 3. Observe the Output

You should see:
```
Sending dog adoption request: DogAdoptionRequest{dogId=1, dogName='Buddy'}
Message sent to topic: dog-adoption-request
==================================================
Received Dog Adoption Request!
Dog ID: 1
Dog Name: Buddy
==================================================
Processing adoption for Buddy...
Adoption request processed successfully!
```

## How It Works

### Producer Pattern

The producer uses `KafkaTemplate` to send messages:

```java
@Component
public class DogAdoptionProducer {

    private final KafkaTemplate<String, DogAdoptionRequest> kafkaTemplate;

    public DogAdoptionProducer(KafkaTemplate<String, DogAdoptionRequest> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(DogAdoptionRequest request) {
        kafkaTemplate.send("dog-adoption-request", request);
    }
}
```

### Consumer Pattern

The consumer uses `@KafkaListener` annotation:

```java
@Component
public class DogAdoptionConsumer {

    @KafkaListener(topics = "dog-adoption-request", groupId = "my-group")
    public void handleDogAdoptionRequest(DogAdoptionRequest request) {
        System.out.println("Received: " + request);
    }
}
```

## Configuration Deep Dive

### Serialization

**Producer** converts Java objects to JSON:
```properties
spring.kafka.producer.value-serializer=org.springframework.kafka.support.serializer.JsonSerializer
```

**Consumer** converts JSON back to Java objects:
```properties
spring.kafka.consumer.value-deserializer=org.springframework.kafka.support.serializer.JsonDeserializer
```

### Security: Trusted Packages

When deserializing JSON, Kafka needs to know which Java classes to trust:

```properties
# Development/Demo (trust all)
spring.kafka.consumer.properties.spring.json.trusted.packages=*

# Production (specific packages only)
spring.kafka.consumer.properties.spring.json.trusted.packages=com.example.kafkaesque.domain
```

### Consumer Groups

Consumer group ID determines message distribution:

```properties
spring.kafka.consumer.group-id=my-group
```

If multiple consumers share a group ID:
- Messages are distributed across consumers
- Each message is processed by only one consumer
- Provides load balancing

If consumers have different group IDs:
- Each consumer receives all messages
- Messages are duplicated
- Useful for multiple subscribers

## Testing

### Run Tests with Embedded Kafka

```bash
mvn test
```

Tests use `@EmbeddedKafka` for isolated testing without Docker.

### Manual Testing

1. Start the application
2. Use Kafka CLI tools to inspect messages:

```bash
# List topics
docker exec kafka-native kafka-topics.sh --bootstrap-server localhost:9092 --list

# Consume messages from topic
docker exec kafka-native kafka-console-consumer.sh \
  --bootstrap-server localhost:9092 \
  --topic dog-adoption-request \
  --from-beginning
```

## Extending the Project

### Add More Topics

1. Add constant in `KafkaTopicConfig`:
```java
public static final String NEW_TOPIC = "my-new-topic";
```

2. Create producer method:
```java
kafkaTemplate.send(KafkaTopicConfig.NEW_TOPIC, payload);
```

3. Create consumer listener:
```java
@KafkaListener(topics = KafkaTopicConfig.NEW_TOPIC, groupId = "my-group")
public void handleNewTopic(MyPayload payload) { ... }
```

### Add REST Endpoint for Sending Messages

```java
@RestController
@RequestMapping("/api/adoptions")
public class AdoptionController {

    private final DogAdoptionProducer producer;

    @PostMapping
    public ResponseEntity<Void> requestAdoption(@RequestBody DogAdoptionRequest request) {
        producer.send(request);
        return ResponseEntity.accepted().build();
    }
}
```

### Add Message Headers

```java
kafkaTemplate.send(
    MessageBuilder
        .withPayload(request)
        .setHeader(KafkaHeaders.TOPIC, TOPIC_NAME)
        .setHeader("custom-header", "value")
        .build()
);
```

## Troubleshooting

### Application Won't Start

1. Check Kafka is running:
```bash
docker ps
docker compose logs kafka
```

2. Verify bootstrap server:
```properties
spring.kafka.bootstrap-servers=localhost:9092
```

### "Type not in trusted packages"

Add the package to trusted packages:
```properties
spring.kafka.consumer.properties.spring.json.trusted.packages=com.example.kafkaesque.domain
```

### Messages Not Being Received

1. Check consumer group ID matches
2. Verify topic name is identical in producer and consumer
3. Check for serialization/deserialization errors in logs

### Kafka Connection Refused

```bash
# Restart Kafka
cd docker
docker compose down
docker compose up -d
```

## Course Wisdom

From the instructor:

> "REST is actually a really bad way to build decoupled systems at scale.
> Everybody that's ever built a system at scale moves away from synchronous
> blocking RPC style interactions. This is why Google created gRPC, LinkedIn
> created Kafka, and Amazon has SQS."

> "Messaging gives you all the benefits of file transfer, shared database,
> and RPC without any of the drawbacks. It's asynchronous by default.
> You can do fire and forget. You don't have to operate at the same time."
