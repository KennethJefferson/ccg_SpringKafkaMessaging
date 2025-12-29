package com.example.kafkaesque.domain;

/**
 * Domain object representing a dog adoption request.
 *
 * This record is used as the payload for Kafka messages,
 * demonstrating JSON serialization/deserialization over Kafka.
 *
 * @param dogId   The unique identifier for the dog
 * @param dogName The name of the dog being adopted
 */
public record DogAdoptionRequest(int dogId, String dogName) {

    /**
     * Factory method for creating adoption requests.
     *
     * @param dogId   The dog's ID
     * @param dogName The dog's name
     * @return A new DogAdoptionRequest instance
     */
    public static DogAdoptionRequest of(int dogId, String dogName) {
        return new DogAdoptionRequest(dogId, dogName);
    }

    @Override
    public String toString() {
        return "DogAdoptionRequest{dogId=%d, dogName='%s'}".formatted(dogId, dogName);
    }
}
