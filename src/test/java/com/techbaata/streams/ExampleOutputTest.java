package com.techbaata.streams;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class ExampleOutputTest {
    @Parameterized.Parameters(name = "{0}")
    public static List<String[]> examples() throws Exception {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                ExampleOutputTest.class.getResourceAsStream("/examples.tsv"), StandardCharsets.UTF_8))) {
            return reader.lines()
                    .map(line -> line.split("\t", 2))
                    .collect(Collectors.toList());
        }
    }

    private final String className;
    private final String expected;

    public ExampleOutputTest(String className, String expected) {
        this.className = className;
        this.expected = expected;
    }

    @Test
    public void printsDocumentedOutput() throws Exception {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        PrintStream original = System.out;
        try (PrintStream captured = new PrintStream(bytes, true, "UTF-8")) {
            System.setOut(captured);
            Class.forName(className).getMethod("main", String[].class).invoke(null, (Object) new String[0]);
        } finally {
            System.setOut(original);
        }
        assertEquals(expected + System.lineSeparator(), bytes.toString("UTF-8"));
    }
}
