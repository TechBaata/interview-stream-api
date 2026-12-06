package com.techbaata.streams.numbers;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import static com.techbaata.streams.model.Samples.numbers;

/**
 * 6. Find the second-highest distinct number.
 * Sample input: numbers()
 * Expected output: Optional[50]
 * Complexity: O(n + k log k) expected time, O(k) space.
 * Edge cases: Fewer than two distinct values yields Optional.empty.
 * Alternative: Track two distinct maxima in one scan for O(1) auxiliary space.
 */
public final class Q006SecondHighest {
    private Q006SecondHighest() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        Optional<Integer> result = input.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
        System.out.println(result);
    }
}
