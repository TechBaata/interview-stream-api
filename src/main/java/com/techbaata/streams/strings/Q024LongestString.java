package com.techbaata.streams.strings;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import static com.techbaata.streams.model.Samples.words;

/**
 * 24. Find the longest string.
 * Sample input: words()
 * Expected output: Optional[Spring]
 * Complexity: O(n) time, O(1) space.
 * Edge cases: Empty input returns Optional.empty; length counts UTF-16 code units.
 */
public final class Q024LongestString {
    private Q024LongestString() {
    }

    public static void main(String[] args) {
        List<String> input = words();
        Optional<String> result = input.stream()
                .max(Comparator.comparingInt(String::length));
        System.out.println(result);
    }
}
