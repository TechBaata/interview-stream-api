package com.techbaata.streams.numbers;

import java.util.List;
import java.util.Map;

import static com.techbaata.streams.model.Samples.numbers;
import static java.util.stream.Collectors.partitioningBy;

/**
 * 12. Partition numbers into even and odd.
 * Sample input: numbers()
 * Expected output: {false=[], true=[10, 20, 30, 10, 40, 50, 20, 60]}
 * Complexity: O(n) time, O(n) space.
 * Edge cases: Both Boolean keys are present.
 */
public final class Q012EvenOddPartition {
    private Q012EvenOddPartition() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        Map<Boolean, List<Integer>> result = input.stream()
                .collect(partitioningBy(n -> n % 2 == 0));
        System.out.println(result);
    }
}
