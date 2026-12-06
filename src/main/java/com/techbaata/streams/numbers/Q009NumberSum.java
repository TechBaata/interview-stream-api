package com.techbaata.streams.numbers;

import java.util.List;

import static com.techbaata.streams.model.Samples.numbers;

/**
 * 9. Find the sum of all numbers.
 * Sample input: numbers()
 * Expected output: 240
 * Complexity: O(n) time, O(1) space.
 * Edge cases: Empty input sums to zero. Using long widens the accumulator.
 * Alternative: input.stream().map(Integer::longValue).reduce(0L, Long::sum).
 */
public final class Q009NumberSum {
    private Q009NumberSum() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        long result = input.stream()
                .mapToLong(Integer::longValue).sum();
        System.out.println(result);
    }
}
