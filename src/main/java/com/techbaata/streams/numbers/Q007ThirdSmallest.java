package com.techbaata.streams.numbers;

import java.util.List;
import java.util.Optional;

import static com.techbaata.streams.model.Samples.numbers;

/**
 * 7. Find the third-smallest distinct number.
 * Sample input: numbers()
 * Expected output: Optional[30]
 * Complexity: O(n + k log k) expected time, O(k) space.
 * Edge cases: Fewer than three distinct values yields Optional.empty.
 */
public final class Q007ThirdSmallest {
    private Q007ThirdSmallest() {
    }

    public static void main(String[] args) {
        List<Integer> input = numbers();
        Optional<Integer> result = input.stream()
                .distinct()
                .sorted()
                .skip(2)
                .findFirst();
        System.out.println(result);
    }
}
