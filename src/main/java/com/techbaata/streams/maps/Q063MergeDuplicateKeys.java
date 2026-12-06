package com.techbaata.streams.maps;

import com.techbaata.streams.model.Employee;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;

import static com.techbaata.streams.model.Samples.employees;
import static com.techbaata.streams.model.Samples.salaryDescending;
import static java.util.stream.Collectors.toMap;

/**
 * 63. Handle duplicate keys by keeping the highest-paid employee in each department.
 * Sample input: employees()
 * Expected output: {IT=Imran, HR=Neha, Finance=Arjun}
 * Complexity: O(n) expected time, O(k) space.
 * Edge cases: Salary ties keep the smallest employee ID.
 */
public final class Q063MergeDuplicateKeys {
    private Q063MergeDuplicateKeys() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Map<String, Employee> result = input.stream()
                .collect(toMap(Employee::getDepartment, Function.identity(), BinaryOperator.minBy(salaryDescending()), LinkedHashMap::new));
        System.out.println(result);
    }
}
