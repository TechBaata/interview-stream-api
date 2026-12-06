package com.techbaata.streams.maps;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Stream;

import static com.techbaata.streams.model.Samples.scoreMap;
import static java.util.stream.Collectors.toMap;

/**
 * 66. Merge two maps and add values for common keys.
 * Sample input: scoreMap("Java", 10, "Kafka", 20)
 * Expected output: {Java=40, Kafka=20, Spring=40}
 * Complexity: O(n + m) expected time, O(k) space.
 * Edge cases: Integer overflow throws ArithmeticException.
 * Alternative: Copy the first map and use Map.merge for the second.
 */
public final class Q066SumMapValues {
    private Q066SumMapValues() {
    }

    public static void main(String[] args) {
        Map<String, Integer> input = scoreMap("Java", 10, "Kafka", 20);
        Map<String, Integer> other = scoreMap("Java", 30, "Spring", 40);
        Map<String, Integer> result = Stream.concat(input.entrySet()
                .stream(), other.entrySet()
                .stream())
                .collect(toMap(Map.Entry::getKey, Map.Entry::getValue, Math::addExact, LinkedHashMap::new));
        System.out.println(result);
    }
}
