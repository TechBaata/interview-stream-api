package com.techbaata.streams.collectors;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static com.techbaata.streams.model.Samples.numbers;
import static com.techbaata.streams.model.Samples.frequencies;

/**
 * 56. Find the most frequently occurring element.
 * Sample input: numbers()
 * Expected output: Optional[10]
 * Complexity: O(n) expected time, O(k) space.
 * Edge cases: Ties choose the smallest number.
 */
public final class Q056MostFrequent {
    private Q056MostFrequent() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        Optional<Integer> result = frequencies(input)
                .entrySet()
                .stream()
                .min(Map.Entry.<Integer, Long>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey()))
                .map(Map.Entry::getKey);
        System.out.println(result);
    }
}
