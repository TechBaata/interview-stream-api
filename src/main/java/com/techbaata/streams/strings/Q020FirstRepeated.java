package com.techbaata.streams.strings;

import java.util.Map;
import java.util.Optional;

import static com.techbaata.streams.model.Samples.frequencies;
import static com.techbaata.streams.model.Samples.characters;

/**
 * 20. Find the first repeated character.
 * Sample input: "swiss"
 * Expected output: Optional[s]
 * Complexity: O(n) expected time, O(n) space.
 * Edge cases: Ranks by first occurrence among repeated characters, so abba gives a.
 * Alternative: For the earliest second occurrence, scan left to right with a seen set.
 */
public final class Q020FirstRepeated {
    private Q020FirstRepeated() {
    }

    public static void main(String[] args) {
        String input = "swiss";
        Optional<String> result = frequencies(characters(input))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .findFirst();
        System.out.println(result);
    }
}
