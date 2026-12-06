package com.techbaata.streams.strings;

import java.util.List;
import java.util.Locale;

import static com.techbaata.streams.model.Samples.words;
import static java.util.stream.Collectors.toList;

/**
 * 23. Convert strings to uppercase and sort.
 * Sample input: words()
 * Expected output: [AZURE, JAVA, JAVA, KAFKA, SPRING]
 * Complexity: O(n log n) comparisons plus casing, O(n) strings.
 * Edge cases: Locale.ROOT makes casing independent of the machine; sort is lexicographic.
 */
public final class Q023UppercaseAndSort {
    private Q023UppercaseAndSort() {
    }

    public static void main(String[] args) {
        List<String> input = words();
        List<String> result = input.stream()
                .map(s -> s.toUpperCase(Locale.ROOT))
                .sorted()
                .collect(toList());
        System.out.println(result);
    }
}
