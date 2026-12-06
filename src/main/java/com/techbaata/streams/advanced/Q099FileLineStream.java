package com.techbaata.streams.advanced;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;

/**
 * 99. Read lines with a resource-owning stream and close the stream with try-with-resources.
 * Sample input: Arrays.asList("Java", "", "Kafka")
 * Expected output: [Java, Kafka]
 * Complexity: O(n) time in text size, O(n) space for collected lines.
 * Edge cases: I/O failures propagate. Empty lines are skipped; whitespace-only lines are retained.
 */
public final class Q099FileLineStream {
    private Q099FileLineStream() {
    }

    public static void main(String[] args) throws IOException {
        List<String> input = Arrays.asList("Java", "", "Kafka");
        Path file = Files.createTempFile("stream-example-", ".txt");
        try {
            Files.write(file, input, StandardCharsets.UTF_8);
            try (Stream<String> lines = Files.lines(file, StandardCharsets.UTF_8)) {
                System.out.println(lines.filter(s -> !s.isEmpty()).collect(toList()));
            }
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
