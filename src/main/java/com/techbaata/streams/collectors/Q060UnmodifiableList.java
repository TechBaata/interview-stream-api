package com.techbaata.streams.collectors;

import java.util.Collections;
import java.util.List;

import static com.techbaata.streams.model.Samples.numbers;
import static java.util.stream.Collectors.collectingAndThen;
import static java.util.stream.Collectors.toList;

/**
 * 60. Convert a list into an unmodifiable list in Java 8.
 * Sample input: numbers()
 * Expected output: [10, 20, 30, 10, 40, 50, 20, 60]
 * Complexity: O(n) time, O(n) space.
 * Edge cases: The collector copies membership. The wrapper is shallow; mutable elements can still change.
 */
public final class Q060UnmodifiableList {
    private Q060UnmodifiableList() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        List<Integer> result = input.stream()
                .collect(collectingAndThen(toList(), Collections::unmodifiableList));
        System.out.println(result);
    }
}
