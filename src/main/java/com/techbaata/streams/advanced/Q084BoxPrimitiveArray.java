package com.techbaata.streams.advanced;

import java.util.Arrays;
import java.util.List;

import static java.util.stream.Collectors.toList;

/**
 * 84. Convert a primitive array into a list.
 * Sample input: new int[]{10, 20, 30}
 * Expected output: [10, 20, 30]
 * Complexity: O(n) time, O(n) space.
 * Edge cases: Stream.of(int[]) would produce a single array element.
 */
public final class Q084BoxPrimitiveArray {
    private Q084BoxPrimitiveArray() {
    }

    public static void main(String[] args) {
        int[] input = new int[]{10, 20, 30};
        List<Integer> result = Arrays.stream(input)
                .boxed()
                .collect(toList());
        System.out.println(result);
    }
}
