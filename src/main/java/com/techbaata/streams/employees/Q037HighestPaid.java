package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.List;
import java.util.Optional;

import static com.techbaata.streams.model.Samples.employees;
import static com.techbaata.streams.model.Samples.salaryDescending;

/**
 * 37. Find the highest-paid employee.
 * Sample input: employees()
 * Expected output: Optional[Arjun]
 * Complexity: O(n) time, O(1) space.
 * Edge cases: Lowest ID wins a tie; empty input yields Optional.empty.
 * Alternative: Use max(comparingLong(Employee::getSalary)) when ties require no policy.
 */
public final class Q037HighestPaid {
    private Q037HighestPaid() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Optional<Employee> result = input.stream()
                .min(salaryDescending());
        System.out.println(result);
    }
}
