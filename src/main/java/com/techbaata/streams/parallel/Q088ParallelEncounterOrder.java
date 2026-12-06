package com.techbaata.streams.parallel;

import java.util.Arrays;
import java.util.List;

import static java.util.stream.Collectors.toList;

/**
 * 88. Preserve encounter order after parallel mapping.
 * Sample input: Arrays.asList(1, 2, 3, 4)
 * Expected output: [1, 4, 9, 16]
 * Complexity: O(n) work, O(n) space.
 * Edge cases: An ordered source and an ordered collector preserve order even when workers finish out of order.
 * Alternative: Use forEachOrdered for ordered side effects when collection is unnecessary.
 */
public final class Q088ParallelEncounterOrder {
    private Q088ParallelEncounterOrder() {
    }

    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(1, 2, 3, 4);
        List<Integer> result = input.parallelStream()
                .map(n -> n * n)
                .collect(toList());
        System.out.println(result);
    }
}
