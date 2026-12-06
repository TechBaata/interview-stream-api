package com.techbaata.streams.advanced;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 98. Measure how many candidates a short-circuiting sequential search evaluates.
 * Sample input: Arrays.asList(1, 3, 4, 6, 8)
 * Expected output: Optional[4], visits=3
 * Complexity: O(n) worst-case time, O(1) space.
 * Edge cases: No match visits every element. The count is a sequential demonstration.
 */
public final class Q098LazySearch {
    private Q098LazySearch() {
    }

    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(1, 3, 4, 6, 8);
        AtomicInteger visits = new AtomicInteger();
        Optional<Integer> first = input.stream()
                .filter(n -> { visits.incrementAndGet(); return n % 2 == 0; })
                .findFirst();
        System.out.println(first + ", visits=" + visits.get());
    }
}
