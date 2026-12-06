package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.List;
import java.util.Map;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.partitioningBy;

/**
 * 49. Partition employees based on salary.
 * Sample input: employees()
 * Expected output: {false=[Priya, Neha], true=[Imran, Rahul, Arjun, Kiran]}
 * Complexity: O(n) time, O(n) space.
 * Edge cases: The threshold is inclusive, and both partitions exist.
 */
public final class Q049SalaryPartition {
    private Q049SalaryPartition() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Map<Boolean, List<Employee>> result = input.stream()
                .collect(partitioningBy(e -> e.getSalary() >= 80_000));
        System.out.println(result);
    }
}
