package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.averagingLong;
import static java.util.stream.Collectors.groupingBy;

/**
 * 42. Find the average salary in each department.
 * Sample input: employees()
 * Expected output: {IT=86666.66666666667, HR=65000.0, Finance=95000.0}
 * Complexity: O(n) expected time, O(k) space.
 * Edge cases: Averages are doubles; use exact decimal arithmetic when rounding policy matters.
 */
public final class Q042AverageSalaryByDepartment {
    private Q042AverageSalaryByDepartment() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Map<String, Double> result = input.stream()
                .collect(groupingBy(Employee::getDepartment, LinkedHashMap::new, averagingLong(Employee::getSalary)));
        System.out.println(result);
    }
}
