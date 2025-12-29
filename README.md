# Project: Spring Kafka Messaging

A Spring Boot application demonstrating Apache Kafka integration with producer/consumer patterns using KafkaTemplate and @KafkaListener annotations.

## Overview

This project showcases:
- **Kafka Producer**: Using `KafkaTemplate` to send messages to Kafka topics
- **Kafka Consumer**: Using `@KafkaListener` annotation to consume messages
- **JSON Serialization**: Configuring JSON serializers/deserializers for complex objects
- **Domain-Driven Design**: Working with domain objects (DogAdoptionRequest) over Kafka

## Tech Stack

- **Java 24**
- **Spring Boot 3.4.x**
- **Spring for Apache Kafka**
- **Apache Kafka** (broker)
- **Jackson** (JSON serialization)
- **Docker** (for Kafka broker)

## Prerequisites

- Java 24 or higher
- Docker and Docker Compose
- Maven 3.9+

## Project Structure

```
Project_SpringKafkaMessaging/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── example/
│       │           └── kafkaesque/
│       │               ├── KafkaesqueApplication.java
│       │               ├── config/
│       │               │   └── KafkaConfig.java
│       │               ├── domain/
│       │               │   └── DogAdoptionRequest.java
│       │               ├── producer/
│       │               │   └── DogAdoptionProducer.java
│       │               └── consumer/
│       │                   └── DogAdoptionConsumer.java
│       └── resources/
│           └── application.properties
├── docker/
│   └── compose.yaml
├── pom.xml
└── README.md
```

## Quick Start

### 1. Start Kafka with Docker

```bash
cd docker
docker compose up -d
```

This starts Kafka using the GraalVM native image (sub-second startup):
- **Kafka Broker**: localhost:9092

### 2. Build the Application

```bash
mvn clean package
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

## Key Concepts from the Course

### KafkaTemplate (Producer)

The `KafkaTemplate` is Spring's abstraction for sending messages to Kafka:

```java
@Autowired
private KafkaTemplate<String, DogAdoptionRequest> kafkaTemplate;

public void send(DogAdoptionRequest request) {
    kafkaTemplate.send(TOPIC_NAME, request);
}
```

### @KafkaListener (Consumer)

The `@KafkaListener` annotation creates message consumers:

```java
@KafkaListener(topics = "dog-adoption-request", groupId = "my-group")
public void handle(DogAdoptionRequest request) {
    System.out.println("Got: " + request);
}
```

### JSON Serialization Configuration

Key properties for JSON support:

```properties
# Producer serializers
spring.kafka.producer.key-serializer=org.apache.kafka.common.serialization.StringSerializer
spring.kafka.producer.value-serializer=org.springframework.kafka.support.serializer.JsonSerializer

# Consumer deserializers
spring.kafka.consumer.key-deserializer=org.apache.kafka.common.serialization.StringDeserializer
spring.kafka.consumer.value-deserializer=org.springframework.kafka.support.serializer.JsonDeserializer

# Trust all packages for JSON deserialization (demo only)
spring.kafka.consumer.properties.spring.json.trusted.packages=*
```

## Configuration Details

### Kafka Properties

| Property | Description |
|----------|-------------|
| `spring.kafka.bootstrap-servers` | Kafka broker address |
| `spring.kafka.consumer.group-id` | Consumer group identifier |
| `spring.kafka.producer.key-serializer` | Serializer for message keys |
| `spring.kafka.producer.value-serializer` | Serializer for message values |
| `spring.kafka.consumer.key-deserializer` | Deserializer for message keys |
| `spring.kafka.consumer.value-deserializer` | Deserializer for message values |
| `spring.json.trusted.packages` | Packages trusted for JSON deserialization |

## Course Notes

### Why Kafka over JMS?

From the lecture:
> "JMS is a very misguided 'standard' from 25 years ago. There's no protocol implied - just Java interfaces. If the broker upgrades, both producer and consumer must upgrade simultaneously. This breaks the whole point of messaging which is to decouple systems."

### Messaging vs RPC

> "REST is actually a really bad way to build decoupled systems at scale. Everybody that's ever built a system at scale moves away from synchronous blocking RPC style interactions. This is why Google created gRPC, LinkedIn created Kafka, and Amazon has SQS."

### Benefits of Messaging

1. **Asynchronous** - Fire and forget capability
2. **Decoupled** - Producer and consumer don't need to be available at the same time
3. **Scalable** - Handle spikes by buffering messages
4. **Resilient** - Messages persist if consumers are down

## Related Technologies

The instructor mentions Spring has support for multiple messaging systems:
- **Spring for Apache Kafka** (used in this project)
- **Spring AMQP** (for RabbitMQ)
- **Spring for Apache Pulsar**

> "If you want to do Pulsar, you add that to the classpath, specify the equivalent configuration. If you want to do RabbitMQ, you do the same. It's as easy as it can be."

## Troubleshooting

### "Type not in trusted packages" Error

Add this property:
```properties
spring.kafka.consumer.properties.spring.json.trusted.packages=*
```

Or specify specific packages for production:
```properties
spring.kafka.consumer.properties.spring.json.trusted.packages=com.example.kafkaesque.domain
```

### Kafka Connection Issues

Ensure Docker is running:
```bash
docker ps
```

Check Kafka logs:
```bash
docker compose logs kafka
```

## License

Educational project based on Enterprise Java - Spring Boot Fundamentals course.
