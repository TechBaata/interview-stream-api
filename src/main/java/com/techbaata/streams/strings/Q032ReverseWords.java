package com.techbaata.streams.strings;

import java.util.regex.Pattern;

import static java.util.stream.Collectors.joining;

/**
 * 32. Reverse each word in a sentence.
 * Sample input: "Java Spring Boot"
 * Expected output: avaJ gnirpS tooB
 * Complexity: O(n) time and space.
 * Edge cases: Whitespace runs are preserved, including leading and trailing whitespace.
 */
public final class Q032ReverseWords {
    private Q032ReverseWords() {
    }

    public static void main(String[] args) {
        String input = "Java Spring Boot";
        Pattern wordBoundary = Pattern.compile("(?<=\\s)(?=\\S)|(?<=\\S)(?=\\s)");
        String result = wordBoundary.splitAsStream(input)
                .map(token -> token.matches("\\s+") ? token : new StringBuilder(token).reverse().toString())
                .collect(joining());
        System.out.println(result);
    }
}
