package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.toMap;

/**
 * 51. Find employees having the same salary.
 * Sample input: employees()
 * Expected output: {90000=[Imran, Kiran]}
 * Complexity: O(n + k log(k + 1)) expected time, O(n) space.
 * Edge cases: Singleton salary groups are removed.
 */
public final class Q051EmployeesWithSameSalary {
    private Q051EmployeesWithSameSalary() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Map<Long, List<Employee>> result = input.stream()
                .collect(groupingBy(Employee::getSalary))
                .entrySet()
                .stream()
                .filter(e -> e.getValue().size() > 1)
                .collect(toMap(Map.Entry::getKey, Map.Entry::getValue, (a, b) -> a, TreeMap::new));
        System.out.println(result);
    }
}
