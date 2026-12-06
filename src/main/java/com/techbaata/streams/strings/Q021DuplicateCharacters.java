package com.techbaata.streams.strings;

import java.util.List;
import java.util.Map;

import static com.techbaata.streams.model.Samples.frequencies;
import static com.techbaata.streams.model.Samples.characters;
import static java.util.stream.Collectors.toList;

/**
 * 21. Find all duplicate characters.
 * Sample input: "swiss"
 * Expected output: [s]
 * Complexity: O(n) expected time, O(n) space.
 * Edge cases: Each repeated code point appears once.
 */
public final class Q021DuplicateCharacters {
    private Q021DuplicateCharacters() {
    }

    public static void main(String[] args) {
        String input = "swiss";
        List<String> result = frequencies(characters(input))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(toList());
        System.out.println(result);
    }
}
