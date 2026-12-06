package com.techbaata.streams.strings;



/**
 * 22. Remove duplicate characters from a string.
 * Sample input: "swiss"
 * Expected output: swi
 * Complexity: O(n) expected time, O(n) space.
 * Edge cases: Preserves first encounter order and supplementary characters.
 */
public final class Q022DistinctCharacters {
    private Q022DistinctCharacters() {
    }

    public static void main(String[] args) {
        String input = "swiss";
        String result = input.codePoints()
                .distinct()
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append).toString();
        System.out.println(result);
    }
}
