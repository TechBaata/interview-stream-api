package com.techbaata.streams.numbers;

import java.util.List;

import static com.techbaata.streams.model.Samples.numbers;
import static java.util.stream.Collectors.toList;

/**
 * 1. Find all even numbers.
 * Sample input: numbers()
 * Expected output: [10, 20, 30, 10, 40, 50, 20, 60]
 * Complexity: O(n) time, O(n) result.
 * Edge cases: Zero and negative even integers qualify.
 * Alternative: For odd numbers use n % 2 != 0.
 */
public final class Q001EvenNumbers {
    private Q001EvenNumbers() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        List<Integer> result = input.stream()
                .filter(n -> n % 2 == 0)
                .collect(toList());
        System.out.println(result);
    }
}
