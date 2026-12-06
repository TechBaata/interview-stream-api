package com.techbaata.streams.advanced;

import java.util.Arrays;
import java.util.List;

/**
 * 78. Find the missing number in a sequence.
 * Sample input: Arrays.asList(1, 2, 4, 5)
 * Expected output: 3
 * Complexity: O(n) time, O(1) space.
 * Edge cases: Assumes 1..n with exactly one missing value and no duplicates. An int-sized bound fits in the long formula.
 * Alternative: XOR the expected and actual values to avoid arithmetic overflow.
 */
public final class Q078MissingNumber {
    private Q078MissingNumber() {
    }

    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(1, 2, 4, 5);
        long upperBound = 5;
        long result = upperBound * (upperBound + 1) / 2 - input.stream()
                .mapToLong(Integer::longValue).sum();
        System.out.println(result);
    }
}
