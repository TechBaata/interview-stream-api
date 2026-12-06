package com.techbaata.streams.collectors;

import java.util.List;
import java.util.Map;

import static com.techbaata.streams.model.Samples.numbers;
import static com.techbaata.streams.model.Samples.frequencies;
import static java.util.stream.Collectors.toList;

/**
 * 55. Find only numbers that occur exactly once.
 * Sample input: numbers()
 * Expected output: [30, 40, 50, 60]
 * Complexity: O(n) expected time, O(k) space.
 * Edge cases: Unlike distinct(), this removes every occurrence of repeated values.
 */
public final class Q055ExactlyOnce {
    private Q055ExactlyOnce() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        List<Integer> result = frequencies(input)
                .entrySet()
                .stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .collect(toList());
        System.out.println(result);
    }
}
