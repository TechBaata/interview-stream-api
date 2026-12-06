package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

/**
 * 48. Find the department with the most employees.
 * Sample input: employees()
 * Expected output: Optional[IT]
 * Complexity: O(n) expected time, O(k) space.
 * Edge cases: Ties choose the alphabetically first department.
 */
public final class Q048LargestDepartment {
    private Q048LargestDepartment() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Optional<String> result = input.stream()
                .collect(groupingBy(Employee::getDepartment, counting()))
                .entrySet()
                .stream()
                .min(Map.Entry.<String, Long>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey()))
                .map(Map.Entry::getKey);
        System.out.println(result);
    }
}
