package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.mapping;
import static java.util.stream.Collectors.toList;

/**
 * 46. Find the names of employees in each department.
 * Sample input: employees()
 * Expected output: {IT=[Imran, Rahul, Kiran], HR=[Priya, Neha], Finance=[Arjun]}
 * Complexity: O(n) expected time, O(n) space.
 * Edge cases: Duplicate names are kept within each department.
 */
public final class Q046NamesByDepartment {
    private Q046NamesByDepartment() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Map<String, List<String>> result = input.stream()
                .collect(groupingBy(Employee::getDepartment, LinkedHashMap::new, mapping(Employee::getName, toList())));
        System.out.println(result);
    }
}
