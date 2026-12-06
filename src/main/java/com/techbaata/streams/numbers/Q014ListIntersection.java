package com.techbaata.streams.numbers;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static java.util.stream.Collectors.toList;

/**
 * 14. Find the intersection of two lists.
 * Sample input: Arrays.asList(1, 2, 3, 4)
 * Expected output: [3, 4]
 * Complexity: O(n + m) expected time, O(m + k) space.
 * Edge cases: Output is distinct and follows the first list.
 */
public final class Q014ListIntersection {
    private Q014ListIntersection() {
    }

    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(1, 2, 3, 4);
        Set<Integer> other = new HashSet<>(Arrays.asList(3, 4, 5, 6));
        List<Integer> result = input.stream()
                .filter(other::contains)
                .distinct()
                .collect(toList());
        System.out.println(result);
    }
}
