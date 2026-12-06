package com.techbaata.streams.numbers;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;

/**
 * 15. Merge two lists and remove duplicates.
 * Sample input: Arrays.asList(1, 2, 3, 4)
 * Expected output: [1, 2, 3, 4, 5, 6]
 * Complexity: O(n + m) expected time, O(k) space.
 * Edge cases: Preserves the first occurrence across both lists.
 */
public final class Q015DistinctUnion {
    private Q015DistinctUnion() {
    }

    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(1, 2, 3, 4);
        List<Integer> result = Stream.concat(input.stream(), Stream.of(3, 4, 5, 6))
                .distinct()
                .collect(toList());
        System.out.println(result);
    }
}
