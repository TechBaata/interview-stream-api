package com.techbaata.streams.strings;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import static com.techbaata.streams.model.Samples.words;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.toList;

/**
 * 25. Group strings by length.
 * Sample input: words()
 * Expected output: {4=[Java, Java], 5=[Kafka, Azure], 6=[Spring]}
 * Complexity: O(n log(k + 1)) time, O(n) space.
 * Edge cases: Empty strings belong to the zero-length group.
 */
public final class Q025GroupByLength {
    private Q025GroupByLength() {
    }

    public static void main(String[] args) {
        List<String> input = words();
        Map<Integer, List<String>> result = input.stream()
                .collect(groupingBy(String::length, TreeMap::new, toList()));
        System.out.println(result);
    }
}
