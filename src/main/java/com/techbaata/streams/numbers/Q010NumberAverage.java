package com.techbaata.streams.numbers;

import java.util.List;
import java.util.OptionalDouble;

import static com.techbaata.streams.model.Samples.numbers;

/**
 * 10. Find the average of all numbers.
 * Sample input: numbers()
 * Expected output: OptionalDouble[30.0]
 * Complexity: O(n) time, O(1) space.
 * Edge cases: Empty input yields OptionalDouble.empty.
 */
public final class Q010NumberAverage {
    private Q010NumberAverage() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        OptionalDouble result = input.stream()
                .mapToInt(Integer::intValue).average();
        System.out.println(result);
    }
}
