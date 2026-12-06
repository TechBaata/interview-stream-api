package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import static com.techbaata.streams.model.Samples.employees;

/**
 * 38. Find the second-highest distinct salary.
 * Sample input: employees()
 * Expected output: Optional[90000]
 * Complexity: O(n + k log k) expected time, O(k) space.
 * Edge cases: A single distinct salary yields Optional.empty.
 */
public final class Q038SecondDistinctSalary {
    private Q038SecondDistinctSalary() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Optional<Long> result = input.stream()
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
        System.out.println(result);
    }
}
