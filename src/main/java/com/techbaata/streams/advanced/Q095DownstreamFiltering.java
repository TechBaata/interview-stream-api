package com.techbaata.streams.advanced;

import com.techbaata.streams.model.Employee;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.summingLong;

/**
 * 95. Keep each department while counting its employees above a pay threshold in Java 8.
 * Sample input: employees()
 * Expected output: {IT=2, HR=0, Finance=1}
 * Complexity: O(n) expected time, O(k) space.
 * Edge cases: Departments with zero qualifying employees remain in the result.
 * Alternative: Java 9 adds Collectors.filtering(predicate, counting()).
 */
public final class Q095DownstreamFiltering {
    private Q095DownstreamFiltering() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Map<String, Long> result = input.stream()
                .collect(groupingBy(Employee::getDepartment, LinkedHashMap::new, summingLong(e -> e.getSalary() > 85_000 ? 1 : 0)));
        System.out.println(result);
    }
}
