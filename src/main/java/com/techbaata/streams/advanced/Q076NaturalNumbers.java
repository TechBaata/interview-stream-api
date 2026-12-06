package com.techbaata.streams.advanced;

import java.util.List;
import java.util.stream.IntStream;

import static java.util.stream.Collectors.toList;

/**
 * 76. Generate the first ten natural numbers.
 * Sample input: 10
 * Expected output: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
 * Complexity: O(n) time, O(n) result.
 * Edge cases: This exercise starts at 1. A bound below 1 produces an empty range.
 */
public final class Q076NaturalNumbers {
    private Q076NaturalNumbers() {
    }

    public static void main(String[] args) {
        int input = 10;
        List<Integer> result = IntStream.rangeClosed(1, input)
                .boxed()
                .collect(toList());
        System.out.println(result);
    }
}
