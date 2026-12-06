package com.techbaata.streams.numbers;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import static com.techbaata.streams.model.Samples.numbers;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

/**
 * 4. Find the frequency of every number.
 * Sample input: numbers()
 * Expected output: {10=2, 20=2, 30=1, 40=1, 50=1, 60=1}
 * Complexity: O(n) expected time, O(k) space.
 * Edge cases: An empty input gives an empty map.
 */
public final class Q004NumberFrequency {
    private Q004NumberFrequency() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        Map<Integer, Long> result = input.stream()
                .collect(groupingBy(Function.identity(), LinkedHashMap::new, counting()));
        System.out.println(result);
    }
}
