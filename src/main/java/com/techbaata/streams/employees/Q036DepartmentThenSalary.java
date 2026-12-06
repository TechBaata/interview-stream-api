package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.Comparator;
import java.util.List;

import static com.techbaata.streams.model.Samples.employees;
import static com.techbaata.streams.model.Samples.salaryDescending;
import static java.util.stream.Collectors.toList;

/**
 * 36. Sort employees by department, then salary descending.
 * Sample input: employees()
 * Expected output: [Arjun, Neha, Priya, Imran, Kiran, Rahul]
 * Complexity: O(n log n) comparisons, O(n) space.
 * Edge cases: Only salary is descending. Department is ascending.
 */
public final class Q036DepartmentThenSalary {
    private Q036DepartmentThenSalary() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        List<Employee> result = input.stream()
                .sorted(Comparator.comparing(Employee::getDepartment).thenComparing(salaryDescending()))
                .collect(toList());
        System.out.println(result);
    }
}
