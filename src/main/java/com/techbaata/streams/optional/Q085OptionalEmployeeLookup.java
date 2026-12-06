package com.techbaata.streams.optional;

import com.techbaata.streams.model.Employee;
import java.util.List;

import static com.techbaata.streams.model.Samples.employees;

/**
 * 85. Safely retrieve an employee using Optional.
 * Sample input: employees()
 * Expected output: Imran
 * Complexity: O(n) worst-case time, O(1) space.
 * Edge cases: Unknown ID gives the fallback. Use orElseGet for expensive fallback work.
 */
public final class Q085OptionalEmployeeLookup {
    private Q085OptionalEmployeeLookup() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        int id = 1;
        String result = input.stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .map(Employee::getName).orElse("Employee not found");
        System.out.println(result);
    }
}
