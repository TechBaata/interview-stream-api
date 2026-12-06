package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.toList;

/**
 * 40. Group employees by department.
 * Sample input: employees()
 * Expected output: {IT=[Imran, Rahul, Kiran], HR=[Priya, Neha], Finance=[Arjun]}
 * Complexity: O(n) expected time, O(n) space.
 * Edge cases: Departments with no employees are absent.
 */
public final class Q040EmployeesByDepartment {
    private Q040EmployeesByDepartment() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Map<String, List<Employee>> result = input.stream()
                .collect(groupingBy(Employee::getDepartment, LinkedHashMap::new, toList()));
        System.out.println(result);
    }
}
