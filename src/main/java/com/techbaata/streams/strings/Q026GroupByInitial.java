package com.techbaata.streams.strings;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.techbaata.streams.model.Samples.words;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.toList;

/**
 * 26. Group strings by their first character.
 * Sample input: words()
 * Expected output: {J=[Java, Java], S=[Spring], K=[Kafka], A=[Azure]}
 * Complexity: O(n) expected time, O(n) space.
 * Edge cases: Skip empty strings. Grouping is case-sensitive.
 */
public final class Q026GroupByInitial {
    private Q026GroupByInitial() {
    }

    public static void main(String[] args) {
        List<String> input = words();
        Map<String, List<String>> result = input.stream()
                .filter(s -> !s.isEmpty())
                .collect(groupingBy(s -> s.substring(0, s.offsetByCodePoints(0, 1)), LinkedHashMap::new, toList()));
        System.out.println(result);
    }
}
