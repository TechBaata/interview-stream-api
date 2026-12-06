package com.techbaata.streams.strings;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

/**
 * 18. Find the frequency of each character.
 * Sample input: "swiss"
 * Expected output: {s=3, w=1, i=1}
 * Complexity: O(n) expected time, O(k) space.
 * Edge cases: Counts Unicode code points; combining sequences can contain multiple code points.
 */
public final class Q018CharacterFrequency {
    private Q018CharacterFrequency() {
    }

    public static void main(String[] args) {
        String input = "swiss";
        Map<String, Long> result = input.codePoints()
                .mapToObj(cp -> new String(Character.toChars(cp)))
                .collect(groupingBy(Function.identity(), LinkedHashMap::new, counting()));
        System.out.println(result);
    }
}
