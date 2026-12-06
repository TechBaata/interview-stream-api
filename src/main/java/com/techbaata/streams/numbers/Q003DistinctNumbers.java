package com.techbaata.streams.numbers;

import java.util.List;

import static com.techbaata.streams.model.Samples.numbers;
import static java.util.stream.Collectors.toList;

/**
 * 3. Remove duplicate elements.
 * Sample input: numbers()
 * Expected output: [10, 20, 30, 40, 50, 60]
 * Complexity: O(n) expected time, O(k) space.
 * Edge cases: Keeps first encounter order.
 * Alternative: Collect into a LinkedHashSet if the result should be a Set.
 */
public final class Q003DistinctNumbers {
    private Q003DistinctNumbers() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        List<Integer> result = input.stream()
                .distinct()
                .collect(toList());
        System.out.println(result);
    }
}
