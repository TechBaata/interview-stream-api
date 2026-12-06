package com.techbaata.streams.strings;

import java.util.List;

import static com.techbaata.streams.model.Samples.words;
import static java.util.stream.Collectors.joining;

/**
 * 27. Join strings with a delimiter.
 * Sample input: words()
 * Expected output: Java, Spring, Kafka, Azure
 * Complexity: O(n + total characters) expected time, O(k + output length) space for k distinct strings.
 * Edge cases: Duplicate strings are removed in encounter order. An empty input gives an empty string.
 * Alternative: Use joining(delimiter, prefix, suffix) to wrap the joined text.
 */
public final class Q027JoinStrings {
    private Q027JoinStrings() {
    }

    public static void main(String[] args) {
        List<String> input = words();
        String result = input.stream()
                .distinct()
                .collect(joining(", "));
        System.out.println(result);
    }
}
