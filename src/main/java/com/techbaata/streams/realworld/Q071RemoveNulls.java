package com.techbaata.streams.realworld;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import static java.util.stream.Collectors.toList;

/**
 * 71. Remove null values from a list.
 * Sample input: Arrays.asList("Java", null, "Kafka", null)
 * Expected output: [Java, Kafka]
 * Complexity: O(n) time, O(n) result.
 * Edge cases: The list itself must be non-null. All-null input yields an empty list.
 */
public final class Q071RemoveNulls {
    private Q071RemoveNulls() {
    }

    public static void main(String[] args) {
        List<String> input = Arrays.asList("Java", null, "Kafka", null);
        List<String> result = input.stream()
                .filter(Objects::nonNull)
                .collect(toList());
        System.out.println(result);
    }
}
