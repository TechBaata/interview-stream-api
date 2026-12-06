package com.techbaata.streams.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.toList;

public final class Samples {
    private Samples() {
    }

    public static List<Integer> numbers() {
        return Arrays.asList(10, 20, 30, 10, 40, 50, 20, 60);
    }

    public static List<String> words() {
        return Arrays.asList("Java", "Spring", "Kafka", "Azure", "Java");
    }

    public static List<Employee> employees() {
        return Arrays.asList(
                new Employee(1, "Imran", "IT", 90_000, 30),
                new Employee(2, "Rahul", "IT", 80_000, 28),
                new Employee(3, "Priya", "HR", 60_000, 29),
                new Employee(4, "Neha", "HR", 70_000, 31),
                new Employee(5, "Arjun", "Finance", 95_000, 35),
                new Employee(6, "Kiran", "IT", 90_000, 32));
    }

    public static Comparator<Employee> salaryDescending() {
        return Comparator.comparingLong(Employee::getSalary)
                .reversed()
                .thenComparingInt(Employee::getId);
    }

    public static Map<String, Integer> scores() {
        Map<String, Integer> result = scoreMap("Java", 90, "Kafka", 70);
        result.put("Spring", 95);
        return result;
    }

    public static Map<String, Integer> scoreMap(String firstKey, int firstValue, String secondKey, int secondValue) {
        Map<String, Integer> result = new LinkedHashMap<>();
        result.put(firstKey, firstValue);
        result.put(secondKey, secondValue);
        return result;
    }

    public static List<Order> orders() {
        return Arrays.asList(
                new Order(Arrays.asList(new OrderItem("K", "Keyboard", 2), new OrderItem("M", "Mouse", 1))),
                new Order(Arrays.asList(new OrderItem("K", "Keyboard", 1), new OrderItem("S", "Monitor", 3))));
    }

    public static List<Transaction> transactions() {
        return Arrays.asList(
                transaction("T1", "A", "10.25", "SUCCESS", 1),
                transaction("T2", "B", "20.00", "SUCCESS", 2),
                transaction("T3", "A", "5.25", "SUCCESS", 3),
                transaction("T4", "B", "99.99", "FAILED", 4));
    }

    private static Transaction transaction(String id, String customer, String amount, String status, int hour) {
        return new Transaction(id, customer, new BigDecimal(amount), status,
                Instant.parse("2025-01-01T0" + hour + ":00:00Z"));
    }

    public static <T> Map<T, Long> frequencies(List<T> input) {
        return input.stream().collect(groupingBy(Function.identity(), LinkedHashMap::new, counting()));
    }

    public static List<String> characters(String input) {
        return input.codePoints()
                .mapToObj(cp -> new String(Character.toChars(cp)))
                .collect(toList());
    }
}
