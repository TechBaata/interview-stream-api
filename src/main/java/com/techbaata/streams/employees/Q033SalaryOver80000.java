package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.List;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.toList;

/**
 * 33. Find employees earning more than 80,000 rupees.
 * Sample input: employees()
 * Expected output: [Imran, Arjun, Kiran]
 * Complexity: O(n) time, O(n) result.
 * Edge cases: A salary of exactly 80,000 is excluded.
 */
public final class Q033SalaryOver80000 {
    private Q033SalaryOver80000() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        List<Employee> result = input.stream()
                .filter(e -> e.getSalary() > 80_000)
                .collect(toList());
        System.out.println(result);
    }
}
