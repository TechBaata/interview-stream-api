package com.techbaata.streams.advanced;

import java.util.List;
import java.util.Spliterator;
import java.util.stream.IntStream;
import java.util.stream.StreamSupport;

import static java.util.stream.Collectors.toList;

/**
 * 94. Split an ordered range and verify partition coverage.
 * Sample input: 12
 * Expected output: [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11]
 * Complexity: O(n) traversal, O(n) result.
 * Edge cases: trySplit may return null. With ORDERED, the split covers a prefix.
 */
public final class Q094SpliteratorSplit {
    private Q094SpliteratorSplit() {
    }

    public static void main(String[] args) {
        int input = 12;
        Spliterator.OfInt suffix = IntStream.range(0, input).spliterator();
        Spliterator.OfInt prefix = suffix.trySplit();
        IntStream left = prefix == null ? IntStream.empty() : StreamSupport.intStream(prefix, false);
        List<Integer> result = IntStream.concat(left, StreamSupport.intStream(suffix, false))
                .boxed()
                .collect(toList());
        System.out.println(result);
    }
}
