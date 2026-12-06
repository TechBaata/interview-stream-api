package com.techbaata.streams.maps;

import com.techbaata.streams.model.Employee;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.toMap;

/**
 * 61. Convert a list of employees into a map from ID to name.
 * Sample input: employees()
 * Expected output: {1=Imran, 2=Rahul, 3=Priya, 4=Neha, 5=Arjun, 6=Kiran}
 * Complexity: O(n) expected time, O(n) space.
 * Edge cases: Duplicate IDs are rejected explicitly.
 */
public final class Q061EmployeeIdToName {
    private Q061EmployeeIdToName() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Map<Integer, String> result = input.stream()
                .collect(toMap(Employee::getId, Employee::getName, (a, b) -> { throw new IllegalArgumentException("Duplicate employee ID"); }, LinkedHashMap::new));
        System.out.println(result);
    }
}
