package com.techbaata.streams.parallel;

import java.util.Arrays;
import java.util.List;

/**
 * 87. Safely use all three arguments of reduce in parallel.
 * Sample input: Arrays.asList("Java", "Kafka", "Spring")
 * Expected output: 15
 * Complexity: O(n) work, O(p) partial results for p partitions.
 * Edge cases: Identity is neutral, and the combiner adds the same units as the accumulator.
 * Alternative: Use mapToLong(String::length).sum() for this particular aggregation.
 */
public final class Q087ParallelLengthReduction {
    private Q087ParallelLengthReduction() {
    }

    public static void main(String[] args) {
        List<String> input = Arrays.asList("Java", "Kafka", "Spring");
        long result = input.parallelStream()
                .reduce(0L, (sum, word) -> sum + word.length(), Long::sum);
        System.out.println(result);
    }
}
