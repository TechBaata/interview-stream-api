package com.techbaata.streams.maps;

import com.techbaata.streams.model.Employee;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.toMap;

/**
 * 62. Convert employee ID to the entire employee object.
 * Sample input: employees()
 * Expected output: {1=Imran, 2=Rahul, 3=Priya, 4=Neha, 5=Arjun, 6=Kiran}
 * Complexity: O(n) expected time, O(n) space.
 * Edge cases: Values retain full employee objects; Employee.toString prints the name.
 */
public final class Q062EmployeeIdToObject {
    private Q062EmployeeIdToObject() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        Map<Integer, Employee> result = input.stream()
                .collect(toMap(Employee::getId, Function.identity(), (a, b) -> { throw new IllegalArgumentException("Duplicate employee ID"); }, LinkedHashMap::new));
        System.out.println(result);
    }
}
