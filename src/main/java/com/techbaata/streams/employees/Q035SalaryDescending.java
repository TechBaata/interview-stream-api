package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.List;

import static com.techbaata.streams.model.Samples.employees;
import static com.techbaata.streams.model.Samples.salaryDescending;
import static java.util.stream.Collectors.toList;

/**
 * 35. Sort employees by salary in descending order.
 * Sample input: employees()
 * Expected output: [Arjun, Imran, Kiran, Rahul, Neha, Priya]
 * Complexity: O(n log n) time, O(n) space.
 * Edge cases: Break salary ties by employee ID.
 */
public final class Q035SalaryDescending {
    private Q035SalaryDescending() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        List<Employee> result = input.stream()
                .sorted(salaryDescending())
                .collect(toList());
        System.out.println(result);
    }
}
