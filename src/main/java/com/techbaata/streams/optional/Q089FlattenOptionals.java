package com.techbaata.streams.optional;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;

/**
 * 89. Flatten present Optional values using Java 8.
 * Sample input: Arrays.asList(Optional.of("Java"), Optional.<String>empty(), Optional.of("Kafka"))
 * Expected output: [Java, Kafka]
 * Complexity: O(n) time, O(n) result.
 * Edge cases: The list may contain empty Optionals; Optional references must be non-null.
 * Alternative: Java 9 adds Optional.stream().
 */
public final class Q089FlattenOptionals {
    private Q089FlattenOptionals() {
    }

    public static void main(String[] args) {
        List<Optional<String>> input = Arrays.asList(Optional.of("Java"), Optional.<String>empty(), Optional.of("Kafka"));
        List<String> result = input.stream()
                .flatMap(value -> value.map(Stream::of).orElseGet(Stream::empty))
                .collect(toList());
        System.out.println(result);
    }
}
