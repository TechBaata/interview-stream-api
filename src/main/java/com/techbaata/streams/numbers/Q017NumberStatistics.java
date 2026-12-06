package com.techbaata.streams.numbers;

import java.util.IntSummaryStatistics;
import java.util.List;

import static com.techbaata.streams.model.Samples.numbers;

/**
 * 17. Get count, sum, min, max and average in one operation.
 * Sample input: numbers()
 * Expected output: count=8, sum=240, min=10, max=60, average=30.0
 * Complexity: O(n) time, O(1) space.
 * Edge cases: For empty input count is zero and extrema are sentinels.
 */
public final class Q017NumberStatistics {
    private Q017NumberStatistics() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        IntSummaryStatistics stats = input.stream()
                .mapToInt(Integer::intValue).summaryStatistics();
        System.out.println("count=" + stats.getCount() + ", sum=" + stats.getSum() + ", min=" + stats.getMin() + ", max=" + stats.getMax() + ", average=" + stats.getAverage());
    }
}
