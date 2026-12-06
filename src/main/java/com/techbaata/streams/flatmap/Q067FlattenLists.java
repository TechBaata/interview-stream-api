package com.techbaata.streams.flatmap;

import java.util.Arrays;
import java.util.List;

import static java.util.stream.Collectors.toList;

/**
 * 67. Flatten a list of lists.
 * Sample input: Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 4), Arrays.asList(5, 6))
 * Expected output: [1, 2, 3, 4, 5, 6]
 * Complexity: O(n + m) time for n lists and m items, O(m) result.
 * Edge cases: Empty nested lists contribute no values. Nested lists must be non-null.
 */
public final class Q067FlattenLists {
    private Q067FlattenLists() {
    }

    public static void main(String[] args) {
        List<List<Integer>> input = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 4), Arrays.asList(5, 6));
        List<Integer> result = input.stream()
                .flatMap(List::stream)
                .collect(toList());
        System.out.println(result);
    }
}
