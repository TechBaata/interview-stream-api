package com.techbaata.streams.strings;

import java.util.Arrays;

/**
 * 30. Check whether two strings are anagrams.
 * Sample input: "listen"
 * Expected output: true
 * Complexity: O(n log n + m log m) time, O(n + m) space.
 * Edge cases: Case and whitespace participate. Two empty strings are anagrams.
 * Alternative: Compare frequency maps for expected linear time.
 */
public final class Q030Anagram {
    private Q030Anagram() {
    }

    public static void main(String[] args) {
        String input = "listen";
        String other = "silent";
        boolean result = Arrays.equals(input.codePoints()
                .sorted().toArray(), other.codePoints()
                .sorted().toArray());
        System.out.println(result);
    }
}
