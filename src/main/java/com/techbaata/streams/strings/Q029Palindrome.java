package com.techbaata.streams.strings;

import java.util.stream.IntStream;

/**
 * 29. Check whether a string is a palindrome.
 * Sample input: "madam"
 * Expected output: true
 * Complexity: O(n) time, O(n) space.
 * Edge cases: Empty string is a palindrome. Spaces and case participate.
 * Alternative: A two-pointer loop can compare code points with O(1) extra space.
 */
public final class Q029Palindrome {
    private Q029Palindrome() {
    }

    public static void main(String[] args) {
        String input = "madam";
        int[] codePoints = input.codePoints().toArray();
        boolean result = IntStream.range(0, codePoints.length / 2).allMatch(i -> codePoints[i] == codePoints[codePoints.length - 1 - i]);
        System.out.println(result);
    }
}
