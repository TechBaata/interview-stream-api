package com.techbaata.streams.employees;

import com.techbaata.streams.model.Employee;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static com.techbaata.streams.model.Samples.employees;
import static com.techbaata.streams.model.Samples.salaryDescending;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.minBy;

/**
 * 45. Find the highest-paid employee in each department.
 * Sample input: employees()
 * Expected output: {IT=Optional[Imran], HR=Optional[Neha], Finance=Optional[Arjun]}
 * Complexity: O(n) expected time, O(k) space.
 * Edge cases: Lowest ID breaks salary ties. Existing groups are nonempty.
 * Alternative: Use toMap with BinaryOperator.minBy when the map should contain employees directly.
 */
public final class Q045HighestPaidByDepartment {
    private Q045HighestPaidByDepartment() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Map<String, Optional<Employee>> result = input.stream()
                .collect(groupingBy(Employee::getDepartment, LinkedHashMap::new, minBy(salaryDescending())));
        System.out.println(result);
    }
}
