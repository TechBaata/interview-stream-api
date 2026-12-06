package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.LongSummaryStatistics;
import java.util.Map;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.summarizingLong;

/**
 * 54. Find salary statistics for each department.
 * Sample input: employees()
 * Expected output: IT: 3/260000/80000/90000/86666.66666666667; HR: 2/130000/60000/70000/65000.0; Finance: 1/95000/95000/95000/95000.0
 * Complexity: O(n) expected time, O(k) space.
 * Edge cases: Printed format is count/sum/min/max/average.
 */
public final class Q054DepartmentSalaryStatistics {
    private Q054DepartmentSalaryStatistics() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Map<String, LongSummaryStatistics> stats = input.stream()
                .collect(groupingBy(Employee::getDepartment, LinkedHashMap::new, summarizingLong(Employee::getSalary)));
        String result = stats.entrySet()
                .stream()
                .map(e -> e.getKey() + ": " + e.getValue().getCount() + "/" + e.getValue().getSum() + "/" + e.getValue().getMin() + "/" + e.getValue().getMax() + "/" + e.getValue().getAverage())
                .collect(joining("; "));
        System.out.println(result);
    }
}
