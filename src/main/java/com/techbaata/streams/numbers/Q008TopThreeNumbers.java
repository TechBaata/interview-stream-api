package com.techbaata.streams.numbers;

import java.util.Comparator;
import java.util.List;

import static com.techbaata.streams.model.Samples.numbers;
import static java.util.stream.Collectors.toList;

/**
 * 8. Find the top three highest distinct numbers.
 * Sample input: numbers()
 * Expected output: [60, 50, 40]
 * Complexity: O(n + k log k) expected time, O(k) space.
 * Edge cases: Returns fewer than three results when necessary.
 * Alternative: Maintain a bounded ordered set for larger inputs.
 */
public final class Q008TopThreeNumbers {
    private Q008TopThreeNumbers() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        List<Integer> result = input.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .collect(toList());
        System.out.println(result);
    }
}
