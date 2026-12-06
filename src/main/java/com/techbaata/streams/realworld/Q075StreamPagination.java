package com.techbaata.streams.realworld;

import com.techbaata.streams.model.Employee;
import java.util.Comparator;
import java.util.List;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.toList;

/**
 * 75. Implement pagination using streams.
 * Sample input: employees()
 * Expected output: [Priya, Neha]
 * Complexity: O(n log n) time, O(n) space.
 * Edge cases: Page numbers start at one; validate positive page and size for dynamic inputs.
 * Alternative: Use indexed paging for sorted lists or database-side pagination for stored records.
 */
public final class Q075StreamPagination {
    private Q075StreamPagination() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        int page = 2;
            int size = 2;
        List<Employee> result = input.stream()
                .sorted(Comparator.comparingInt(Employee::getId))
                .skip((long) (page - 1) * size)
                .limit(size)
                .collect(toList());
        System.out.println(result);
    }
}
