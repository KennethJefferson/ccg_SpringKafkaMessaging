# CLAUDE.md - AI Assistant Context

## Project Overview

This is a Spring Boot application demonstrating Apache Kafka integration with producer/consumer patterns. It was generated from the "Enterprise Java - Spring Boot Fundamentals" course transcript (Day 2 - Part 3).

## Key Files

| File | Purpose |
|------|---------|
| `KafkaesqueApplication.java` | Main Spring Boot entry point |
| `DogAdoptionRequest.java` | Domain record for Kafka message payload |
| `DogAdoptionProducer.java` | Sends messages using KafkaTemplate |
| `DogAdoptionConsumer.java` | Receives messages via @KafkaListener |
| `KafkaTopicConfig.java` | Shared topic and group constants |
| `application.properties` | Kafka serialization configuration |
| `docker/compose.yaml` | Kafka broker (GraalVM native) |

## Architecture

```
┌─────────────────────┐      ┌─────────────────┐      ┌─────────────────────┐
│  DogAdoptionProducer│ ───► │  Kafka Broker   │ ───► │ DogAdoptionConsumer │
│  (KafkaTemplate)    │      │  (Docker)       │      │ (@KafkaListener)    │
└─────────────────────┘      └─────────────────┘      └─────────────────────┘
         │                                                     │
         │                                                     │
         ▼                                                     ▼
┌─────────────────────┐                            ┌─────────────────────┐
│ DogAdoptionRequest  │                            │ DogAdoptionRequest  │
│ (JSON Serialized)   │                            │ (JSON Deserialized) │
└─────────────────────┘                            └─────────────────────┘
```

## Common Tasks

### Start Kafka
```bash
cd docker && docker compose up -d
```

### Run Application
```bash
mvn spring-boot:run
```

### Run Tests
```bash
mvn test
```

### Build Native Image (optional)
```bash
mvn -Pnative native:compile
```

## Configuration Patterns

### Producer Configuration
- Uses `JsonSerializer` for value serialization
- `StringSerializer` for keys
- Auto-configured via `spring.kafka.producer.*` properties

### Consumer Configuration
- Uses `JsonDeserializer` for value deserialization
- Requires trusted packages configuration
- Consumer group ID controls message distribution

## Extension Points

1. **Add new topics**: Update `KafkaTopicConfig`, create producer/consumer
2. **Add REST endpoint**: Inject `DogAdoptionProducer`, call `send()`
3. **Change serialization**: Update `application.properties` serializer classes
4. **Add error handling**: Implement `ErrorHandler` bean or use `@KafkaListener(errorHandler=...)`

## Course Context

From the instructor:
- Kafka is preferred over JMS due to protocol stability
- JSON serialization requires explicit trusted packages configuration
- Consumer groups prevent message duplication across partitions
- GraalVM native Kafka image enables sub-second broker startup

## Dependencies

- `spring-kafka` - Core Spring Kafka support
- `spring-boot-starter-web` - Required for JSON serialization (Jackson)
- `spring-kafka-test` - Testing with embedded Kafka
