package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

/**
 * 41. Count employees in each department.
 * Sample input: employees()
 * Expected output: {IT=3, HR=2, Finance=1}
 * Complexity: O(n) expected time, O(k) space.
 * Edge cases: Use long counts; absent departments have no entry.
 */
public final class Q041DepartmentCounts {
    private Q041DepartmentCounts() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Map<String, Long> result = input.stream()
                .collect(groupingBy(Employee::getDepartment, LinkedHashMap::new, counting()));
        System.out.println(result);
    }
}
