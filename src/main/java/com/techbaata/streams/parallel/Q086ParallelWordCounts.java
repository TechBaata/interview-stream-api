package com.techbaata.streams.parallel;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingByConcurrent;

/**
 * 86. Count words with a concurrent collector and display them in key order.
 * Sample input: Arrays.asList("java", "kafka", "java", "spring", "kafka", "java")
 * Expected output: {java=3, kafka=2, spring=1}
 * Complexity: O(n + k log k) expected work, O(k) result space.
 * Edge cases: Repeated keys can cause contention. Measure before choosing parallel execution.
 */
public final class Q086ParallelWordCounts {
    private Q086ParallelWordCounts() {
    }

    public static void main(String[] args) {
        List<String> input = Arrays.asList("java", "kafka", "java", "spring", "kafka", "java");
        Map<String, Long> counts = input.parallelStream().unordered()
                .collect(groupingByConcurrent(Function.identity(), counting()));
        Map<String, Long> result = new TreeMap<>(counts);
        System.out.println(result);
    }
}
