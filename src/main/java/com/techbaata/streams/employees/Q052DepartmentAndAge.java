package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.toList;

/**
 * 52. Group employees by department and then by age.
 * Sample input: employees()
 * Expected output: {IT={28=[Rahul], 30=[Imran], 32=[Kiran]}, HR={29=[Priya], 31=[Neha]}, Finance={35=[Arjun]}}
 * Complexity: O(n log(k + 1)) time with k distinct ages, O(n) space.
 * Edge cases: Employees of the same age and department share one bucket.
 */
public final class Q052DepartmentAndAge {
    private Q052DepartmentAndAge() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Map<String, Map<Integer, List<Employee>>> result = input.stream()
                .collect(groupingBy(Employee::getDepartment, LinkedHashMap::new, groupingBy(Employee::getAge, TreeMap::new, toList())));
        System.out.println(result);
    }
}
