package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.averagingLong;
import static java.util.stream.Collectors.groupingBy;

/**
 * 43. Find the department with the highest average salary.
 * Sample input: employees()
 * Expected output: Optional[Finance]
 * Complexity: O(n) expected time, O(k) space.
 * Edge cases: Equal averages choose the alphabetically first department.
 */
public final class Q043HighestDepartmentAverage {
    private Q043HighestDepartmentAverage() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Optional<String> result = input.stream()
                .collect(groupingBy(Employee::getDepartment, averagingLong(Employee::getSalary)))
                .entrySet()
                .stream()
                .min(Map.Entry.<String, Double>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey()))
                .map(Map.Entry::getKey);
        System.out.println(result);
    }
}
