package com.techbaata.streams.strings;

import java.util.Locale;
import java.util.stream.Stream;

/**
 * 31. Count vowels in a string.
 * Sample input: "education"
 * Expected output: 5
 * Complexity: O(n) time, O(n) space for lowercasing.
 * Edge cases: Uses the five English vowels; accented letters are excluded.
 */
public final class Q031VowelCount {
    private Q031VowelCount() {
    }

    public static void main(String[] args) {
        String input = "education";
        long result = input.toLowerCase(Locale.ROOT).codePoints()
                .filter(cp -> "aeiou".indexOf(cp) >= 0).count();
        System.out.println(result);
    }
}
