package com.techbaata.streams.maps;

import java.util.LinkedHashMap;
import java.util.Map;

import static com.techbaata.streams.model.Samples.scores;
import static java.util.stream.Collectors.toMap;

/**
 * 64. Sort a map by its values.
 * Sample input: scores()
 * Expected output: {Spring=95, Java=90, Kafka=70}
 * Complexity: O(n log n) time, O(n) space.
 * Edge cases: Use LinkedHashMap to preserve sorted insertion order. Equal scores sort by key.
 */
public final class Q064SortMapByValues {
    private Q064SortMapByValues() {
    }

    public static void main(String[] args) {
        Map<String, Integer> input = scores();
        Map<String, Integer> result = input.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey()))
                .collect(toMap(Map.Entry::getKey, Map.Entry::getValue, (a, b) -> a, LinkedHashMap::new));
        System.out.println(result);
    }
}
