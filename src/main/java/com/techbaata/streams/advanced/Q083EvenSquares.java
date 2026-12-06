package com.techbaata.streams.advanced;

import java.util.List;

import static com.techbaata.streams.model.Samples.numbers;

/**
 * 83. Calculate the sum of squares of even numbers.
 * Sample input: numbers()
 * Expected output: 9600
 * Complexity: O(n) time, O(1) space.
 * Edge cases: Widen before multiplication; summing beyond Long.MAX_VALUE throws.
 */
public final class Q083EvenSquares {
    private Q083EvenSquares() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        long result = input.stream()
                .filter(n -> n % 2 == 0)
                .mapToLong(n -> (long) n * n)
                .reduce(0L, Math::addExact);
        System.out.println(result);
    }
}
