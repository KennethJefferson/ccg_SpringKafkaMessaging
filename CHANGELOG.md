# Changelog

All notable changes to this project will be documented in this file.

## [1.0.0] - 2024-12-29

### Added

- Initial project setup based on Enterprise Java - Spring Boot Fundamentals course
- **Domain Model**
  - `DogAdoptionRequest` record with `dogId` and `dogName` fields
  - JSON serialization support via Spring Kafka JsonSerializer

- **Kafka Producer**
  - `DogAdoptionProducer` component using `KafkaTemplate`
  - Auto-send on application startup via `@EventListener(ApplicationReadyEvent.class)`
  - Public `send()` methods for programmatic message sending
  - Support for keyed messages for partition control

- **Kafka Consumer**
  - `DogAdoptionConsumer` component using `@KafkaListener`
  - Configured consumer group ID for message distribution
  - Processing logic with simulated business operations

- **Configuration**
  - `application.properties` with full Kafka producer/consumer settings
  - JSON serializer/deserializer configuration
  - Trusted packages configuration for JSON deserialization
  - Reduced Kafka driver logging verbosity

- **Docker Support**
  - `compose.yaml` with Apache Kafka native image (GraalVM)
  - Sub-second Kafka broker startup
  - Auto-create topics enabled

- **Testing**
  - Integration tests with `@EmbeddedKafka`
  - Producer/consumer verification tests
  - Test-specific properties for isolated testing

- **Documentation**
  - Comprehensive README with course notes
  - USAGE guide with examples
  - CLAUDE.md for AI assistant context

### Technical Details

- Java 24
- Spring Boot 3.4.1
- Spring for Apache Kafka
- Apache Kafka (GraalVM native image)
- Jackson JSON serialization

### Course Concepts Covered

- KafkaTemplate pattern for producing messages
- @KafkaListener annotation for consuming messages
- JSON serialization/deserialization configuration
- Consumer groups and message distribution
- Trusted packages security consideration
- Comparison: Kafka vs JMS vs other messaging systems
- Benefits of asynchronous messaging over RPC
