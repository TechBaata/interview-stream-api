package com.techbaata.streams.strings;

import java.util.Map;
import java.util.Optional;

import static com.techbaata.streams.model.Samples.frequencies;
import static com.techbaata.streams.model.Samples.characters;

/**
 * 19. Find the first non-repeating character.
 * Sample input: "swiss"
 * Expected output: Optional[w]
 * Complexity: O(n) expected time, O(n) space.
 * Edge cases: Empty or all-repeated input yields Optional.empty.
 */
public final class Q019FirstNonRepeating {
    private Q019FirstNonRepeating() {
    }

    public static void main(String[] args) {
        String input = "swiss";
        Optional<String> result = frequencies(characters(input))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst();
        System.out.println(result);
    }
}
