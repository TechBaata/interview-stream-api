package com.techbaata.streams.advanced;

import java.util.List;
import java.util.LongSummaryStatistics;

import static com.techbaata.streams.model.Samples.numbers;

/**
 * 97. Compute sum and count in one primitive stream traversal.
 * Sample input: numbers()
 * Expected output: sum=240, count=8
 * Complexity: O(n) time, O(1) sequential space.
 * Edge cases: Empty stream has zero sum and count.
 * Alternative: Java 12 teeing can combine two arbitrary downstream collectors.
 */
public final class Q097SharedAggregation {
    private Q097SharedAggregation() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        LongSummaryStatistics stats = input.stream()
                .mapToLong(Integer::longValue).summaryStatistics();
        System.out.println("sum=" + stats.getSum() + ", count=" + stats.getCount());
    }
}
