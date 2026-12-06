package com.techbaata.streams.numbers;

import java.util.List;
import java.util.OptionalDouble;

import static com.techbaata.streams.model.Samples.numbers;
import static java.util.stream.Collectors.toList;

/**
 * 11. Find numbers greater than the average.
 * Sample input: numbers()
 * Expected output: [40, 50, 60]
 * Complexity: O(n) time, O(n) result.
 * Edge cases: An empty input yields an empty list. Equality to the mean is excluded.
 */
public final class Q011AboveAverageNumbers {
    private Q011AboveAverageNumbers() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        OptionalDouble mean = input.stream()
                .mapToInt(Integer::intValue).average();
        List<Integer> result = input.stream()
                .filter(n -> mean.isPresent() && n > mean.getAsDouble())
                .collect(toList());
        System.out.println(result);
    }
}
