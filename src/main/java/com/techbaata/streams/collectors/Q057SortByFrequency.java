package com.techbaata.streams.collectors;

import java.util.List;
import java.util.Map;

import static com.techbaata.streams.model.Samples.numbers;
import static com.techbaata.streams.model.Samples.frequencies;
import static java.util.stream.Collectors.toList;

/**
 * 57. Sort numbers by frequency in descending order.
 * Sample input: numbers()
 * Expected output: [10, 20, 30, 40, 50, 60]
 * Complexity: O(n + k log k) expected time, O(k) space.
 * Edge cases: Outputs distinct keys and breaks frequency ties numerically.
 */
public final class Q057SortByFrequency {
    private Q057SortByFrequency() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        List<Integer> result = frequencies(input)
                .entrySet()
                .stream()
                .sorted(Map.Entry.<Integer, Long>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey()))
                .map(Map.Entry::getKey)
                .collect(toList());
        System.out.println(result);
    }
}
