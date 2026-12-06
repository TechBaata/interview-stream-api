package com.techbaata.streams.maps;

import java.util.LinkedHashMap;
import java.util.Map;

import static com.techbaata.streams.model.Samples.scores;
import static java.util.stream.Collectors.toMap;

/**
 * 65. Filter a map based on values.
 * Sample input: scores()
 * Expected output: {Java=90, Spring=95}
 * Complexity: O(n) expected time, O(n) result.
 * Edge cases: Scores equal to 80 do not qualify.
 */
public final class Q065FilterMap {
    private Q065FilterMap() {
    }

    public static void main(String[] args) {
        Map<String, Integer> input = scores();
        Map<String, Integer> result = input.entrySet()
                .stream()
                .filter(e -> e.getValue() > 80)
                .collect(toMap(Map.Entry::getKey, Map.Entry::getValue, (a, b) -> a, LinkedHashMap::new));
        System.out.println(result);
    }
}
