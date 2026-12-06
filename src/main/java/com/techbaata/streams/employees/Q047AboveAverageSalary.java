package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.List;
import java.util.OptionalDouble;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.toList;

/**
 * 47. Find employees earning more than the average salary.
 * Sample input: employees()
 * Expected output: [Imran, Arjun, Kiran]
 * Complexity: O(n) time, O(n) result.
 * Edge cases: The sample average is 485000 / 6 = 80833.33333333333. Rahul is below it.
 */
public final class Q047AboveAverageSalary {
    private Q047AboveAverageSalary() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        OptionalDouble average = input.stream()
                .mapToLong(Employee::getSalary).average();
        List<Employee> result = input.stream()
                .filter(e -> average.isPresent() && e.getSalary() > average.getAsDouble())
                .collect(toList());
        System.out.println(result);
    }
}
