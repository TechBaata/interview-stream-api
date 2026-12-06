package com.techbaata.streams.collectors;

import java.util.List;
import java.util.Map;

import static com.techbaata.streams.model.Samples.numbers;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.partitioningBy;

/**
 * 59. Count even and odd numbers separately.
 * Sample input: numbers()
 * Expected output: {false=0, true=8}
 * Complexity: O(n) time, O(1) space.
 * Edge cases: Both parity keys exist even for empty input.
 */
public final class Q059ParityCounts {
    private Q059ParityCounts() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        Map<Boolean, Long> result = input.stream()
                .collect(partitioningBy(n -> n % 2 == 0, counting()));
        System.out.println(result);
    }
}
