package com.techbaata.streams.numbers;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static java.util.stream.Collectors.toList;

/**
 * 16. Find elements present in one list but not another.
 * Sample input: Arrays.asList(1, 2, 3, 4)
 * Expected output: [1, 2]
 * Complexity: O(n + m) expected time, O(m + n) including output.
 * Edge cases: Preserves duplicates from the first list if they are absent from the second.
 */
public final class Q016ListDifference {
    private Q016ListDifference() {
    }

    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(1, 2, 3, 4);
        Set<Integer> excluded = new HashSet<>(Arrays.asList(3, 4, 5, 6));
        List<Integer> result = input.stream()
                .filter(n -> !excluded.contains(n))
                .collect(toList());
        System.out.println(result);
    }
}
