package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.toList;

/**
 * 39. Find all employees earning the second-highest salary.
 * Sample input: employees()
 * Expected output: [Imran, Kiran]
 * Complexity: O(n + k log k) expected time, O(k + result size) space.
 * Edge cases: Return every tie at the second distinct salary.
 */
public final class Q039EmployeesWithSecondSalary {
    private Q039EmployeesWithSecondSalary() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Optional<Long> second = input.stream()
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
        List<Employee> result = input.stream()
                .filter(e -> second.isPresent() && e.getSalary() == second.get())
                .collect(toList());
        System.out.println(result);
    }
}
