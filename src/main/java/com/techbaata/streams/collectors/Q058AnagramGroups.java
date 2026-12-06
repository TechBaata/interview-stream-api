package com.techbaata.streams.collectors;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.toList;

/**
 * 58. Group anagrams together.
 * Sample input: Arrays.asList("eat", "tea", "tan", "ate", "nat", "bat")
 * Expected output: {aet=[eat, tea, ate], ant=[tan, nat], abt=[bat]}
 * Complexity: O(sum of L log(L + 1)) time, O(total text length) space.
 * Edge cases: Case and punctuation are significant. Empty words share one group.
 */
public final class Q058AnagramGroups {
    private Q058AnagramGroups() {
    }

    public static void main(String[] args) {
        List<String> input = Arrays.asList("eat", "tea", "tan", "ate", "nat", "bat");
        Map<String, List<String>> result = input.stream()
                .collect(groupingBy(word -> word.codePoints()
                .sorted()
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append).toString(), LinkedHashMap::new, toList()));
        System.out.println(result);
    }
}
