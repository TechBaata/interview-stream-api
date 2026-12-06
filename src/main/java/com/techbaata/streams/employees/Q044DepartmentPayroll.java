package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.summingLong;

/**
 * 44. Find the total salary of each department.
 * Sample input: employees()
 * Expected output: {IT=260000, HR=130000, Finance=95000}
 * Complexity: O(n) expected time, O(k) space.
 * Edge cases: Long totals assume no overflow; use BigDecimal when currency needs decimals.
 */
public final class Q044DepartmentPayroll {
    private Q044DepartmentPayroll() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Map<String, Long> result = input.stream()
                .collect(groupingBy(Employee::getDepartment, LinkedHashMap::new, summingLong(Employee::getSalary)));
        System.out.println(result);
    }
}
