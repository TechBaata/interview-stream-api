package com.techbaata.streams.advanced;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

/**
 * 92. Compute a median without integer overflow when averaging the two middle values.
 * Sample input: Arrays.asList(Integer.MAX_VALUE, 2, 3, 8)
 * Expected output: OptionalDouble[5.5]
 * Complexity: O(n log n) time, O(n) space.
 * Edge cases: Empty input yields no median; widening before addition avoids int overflow.
 * Alternative: Quickselect can avoid sorting the entire input.
 */
public final class Q092Median {
    private Q092Median() {
    }

    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(Integer.MAX_VALUE, 2, 3, 8);
        int[] sorted = input.stream()
                .mapToInt(Integer::intValue)
                .sorted().toArray();
        int middle = sorted.length / 2;
        OptionalDouble result = OptionalDouble.empty();
        if (sorted.length != 0) {
            double value = sorted.length % 2 == 0
                    ? ((long) sorted[middle - 1] + sorted[middle]) / 2.0
                    : sorted[middle];
            result = OptionalDouble.of(value);
        }
        System.out.println(result);
    }
}
