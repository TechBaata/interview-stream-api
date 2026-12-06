package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.techbaata.streams.model.Samples.employees;
import static com.techbaata.streams.model.Samples.salaryDescending;
import static java.util.stream.Collectors.collectingAndThen;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.toList;

/**
 * 50. Find the top two highest-paid employees in each department.
 * Sample input: employees()
 * Expected output: {IT=[Imran, Kiran], HR=[Neha, Priya], Finance=[Arjun]}
 * Complexity: O(n log n) worst-case time, O(n) space.
 * Edge cases: Ranks employees, so tied salaries can fill both positions.
 * Alternative: Use a bounded priority queue per department to avoid full sorts.
 */
public final class Q050TopTwoByDepartment {
    private Q050TopTwoByDepartment() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Map<String, List<Employee>> result = input.stream()
                .collect(groupingBy(Employee::getDepartment, LinkedHashMap::new, collectingAndThen(toList(), group -> group.stream()
                .sorted(salaryDescending())
                .limit(2)
                .collect(toList()))));
        System.out.println(result);
    }
}
