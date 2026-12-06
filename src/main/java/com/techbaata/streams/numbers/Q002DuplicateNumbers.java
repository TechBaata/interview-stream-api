package com.techbaata.streams.numbers;

import java.util.List;
import java.util.Map;

import static com.techbaata.streams.model.Samples.numbers;
import static com.techbaata.streams.model.Samples.frequencies;
import static java.util.stream.Collectors.toList;

/**
 * 2. Find duplicate elements.
 * Sample input: numbers()
 * Expected output: [10, 20]
 * Complexity: O(n) expected time and O(k) space.
 * Edge cases: Each repeated value appears once.
 */
public final class Q002DuplicateNumbers {
    private Q002DuplicateNumbers() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        List<Integer> result = frequencies(input)
                .entrySet()
                .stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(toList());
        System.out.println(result);
    }
}
