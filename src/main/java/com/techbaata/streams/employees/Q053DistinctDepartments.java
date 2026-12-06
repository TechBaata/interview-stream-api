package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.List;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.toList;

/**
 * 53. Find all unique department names.
 * Sample input: employees()
 * Expected output: [IT, HR, Finance]
 * Complexity: O(n) expected time, O(k) space.
 * Edge cases: First encounter determines department order.
 */
public final class Q053DistinctDepartments {
    private Q053DistinctDepartments() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        List<String> result = input.stream()
                .map(Employee::getDepartment)
                .distinct()
                .collect(toList());
        System.out.println(result);
    }
}
