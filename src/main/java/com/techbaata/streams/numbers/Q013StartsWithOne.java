package com.techbaata.streams.numbers;

import java.util.List;

import static com.techbaata.streams.model.Samples.numbers;
import static java.util.stream.Collectors.toList;

/**
 * 13. Find numbers starting with 1.
 * Sample input: numbers()
 * Expected output: [10, 10]
 * Complexity: O(n) time for fixed-width integers, O(n) result.
 * Edge cases: Uses signed decimal representation, so -10 is excluded.
 */
public final class Q013StartsWithOne {
    private Q013StartsWithOne() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        List<Integer> result = input.stream()
                .filter(n -> Integer.toString(n).startsWith("1"))
                .collect(toList());
        System.out.println(result);
    }
}
