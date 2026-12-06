package com.techbaata.streams.strings;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

/**
 * 28. Find the frequency of each word in a sentence.
 * Sample input: "Java is good and Java is powerful"
 * Expected output: {java=2, is=2, good=1, and=1, powerful=1}
 * Complexity: O(n) expected time and O(n) space in text length.
 * Edge cases: Hyphens and apostrophes split words under this tokenization policy.
 */
public final class Q028WordFrequency {
    private Q028WordFrequency() {
    }

    public static void main(String[] args) {
        String input = "Java is good and Java is powerful";
        Map<String, Long> result = Arrays.stream(input.toLowerCase(Locale.ROOT).split("[^\\p{L}\\p{N}]+"))
                .filter(s -> !s.isEmpty())
                .collect(groupingBy(Function.identity(), LinkedHashMap::new, counting()));
        System.out.println(result);
    }
}
