package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.List;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.toList;

/**
 * 34. Extract employee names.
 * Sample input: employees()
 * Expected output: [Imran, Rahul, Priya, Neha, Arjun, Kiran]
 * Complexity: O(n) time, O(n) result.
 * Edge cases: Duplicate names are retained.
 */
public final class Q034EmployeeNames {
    private Q034EmployeeNames() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        List<String> result = input.stream()
                .map(Employee::getName)
                .collect(toList());
        System.out.println(result);
    }
}
