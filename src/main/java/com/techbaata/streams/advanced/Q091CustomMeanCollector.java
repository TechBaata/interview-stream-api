package com.techbaata.streams.advanced;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.Collector;

/**
 * 91. Implement a mergeable collector for the mean.
 * Sample input: Arrays.asList(2, 4, 8, 10)
 * Expected output: OptionalDouble[6.0]
 * Complexity: O(n) work, O(p) space for p partial states.
 * Edge cases: Empty input yields OptionalDouble.empty. Each partial state owns its array.
 * Alternative: Use mapToInt(Integer::intValue).average() for a built-in implementation.
 */
public final class Q091CustomMeanCollector {
    private Q091CustomMeanCollector() {
    }

    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(2, 4, 8, 10);
        Collector<Integer, long[], OptionalDouble> collector = Collector.of(
                () -> new long[2],
                (state, value) -> {
                    state[0] += value;
                    state[1]++;
                },
                (left, right) -> {
                    left[0] += right[0];
                    left[1] += right[1];
                    return left;
                },
                state -> state[1] == 0
                        ? OptionalDouble.empty()
                        : OptionalDouble.of((double) state[0] / state[1]));
        OptionalDouble result = input.parallelStream()
                .collect(collector);
        System.out.println(result);
    }
}
