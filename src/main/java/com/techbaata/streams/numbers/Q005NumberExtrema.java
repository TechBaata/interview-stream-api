package com.techbaata.streams.numbers;

import java.util.IntSummaryStatistics;
import java.util.List;

import static com.techbaata.streams.model.Samples.numbers;

/**
 * 5. Find the maximum and minimum numbers.
 * Sample input: numbers()
 * Expected output: min=10, max=60
 * Complexity: O(n) time, O(1) space.
 * Edge cases: Check count before reading extrema; empty statistics have sentinel values.
 * Alternative: Use separate min and max calls if an Optional is preferred.
 */
public final class Q005NumberExtrema {
    private Q005NumberExtrema() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        IntSummaryStatistics stats = input.stream()
                .mapToInt(Integer::intValue).summaryStatistics();
        System.out.println(stats.getCount() == 0 ? "empty" : "min=" + stats.getMin() + ", max=" + stats.getMax());
    }
}
