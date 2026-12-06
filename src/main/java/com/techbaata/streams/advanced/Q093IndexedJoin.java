package com.techbaata.streams.advanced;

import com.techbaata.streams.model.Employee;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.toList;

/**
 * 93. Join employees to a department label using an indexed lookup.
 * Sample input: employees()
 * Expected output: [Imran=Engineering, Rahul=Engineering, Priya=People, Neha=People, Arjun=Unmapped, Kiran=Engineering]
 * Complexity: O(n + m) expected time, O(m + n) including output.
 * Edge cases: Unknown departments retain their employee row and get a fallback label.
 */
public final class Q093IndexedJoin {
    private Q093IndexedJoin() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Map<String, String> labels = new HashMap<>();
        labels.put("IT", "Engineering");
        labels.put("HR", "People");
        List<String> result = input.stream()
                .map(e -> e.getName() + "=" + labels.getOrDefault(e.getDepartment(), "Unmapped"))
                .collect(toList());
        System.out.println(result);
    }
}
