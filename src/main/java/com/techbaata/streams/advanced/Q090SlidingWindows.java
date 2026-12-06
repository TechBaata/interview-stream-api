package com.techbaata.streams.advanced;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

import static java.util.stream.Collectors.toList;

/**
 * 90. Build complete sliding windows from a random-access list.
 * Sample input: Arrays.asList(1, 2, 3, 4, 5)
 * Expected output: [[1, 2, 3], [2, 3, 4], [3, 4, 5]]
 * Complexity: O(n + w × output count) time, O(w × output count) result.
 * Edge cases: A window wider than the list gives no results. Copies avoid backed sublist views.
 */
public final class Q090SlidingWindows {
    private Q090SlidingWindows() {
    }

    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(1, 2, 3, 4, 5);
        int width = 3;
        if (width <= 0) { throw new IllegalArgumentException("Window width must be positive"); }
        List<List<Integer>> result = IntStream.rangeClosed(0, input.size() - width)
                .mapToObj(i -> new ArrayList<>(input.subList(i, i + width)))
                .collect(toList());
        System.out.println(result);
    }
}
