package com.techbaata.streams.realworld;

import com.techbaata.streams.model.Employee;
import com.techbaata.streams.model.EmployeeDto;
import java.util.List;

import static com.techbaata.streams.model.Samples.employees;
import static java.util.stream.Collectors.toList;

/**
 * 70. Convert entities into DTOs.
 * Sample input: employees()
 * Expected output: [1:Imran/IT, 2:Rahul/IT, 3:Priya/HR, 4:Neha/HR, 5:Arjun/Finance, 6:Kiran/IT]
 * Complexity: O(n) time, O(n) space.
 * Edge cases: DTOs omit salary and age. Source entities must be non-null.
 */
public final class Q070EmployeeDtos {
    private Q070EmployeeDtos() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        List<EmployeeDto> result = input.stream()
                .map(e -> new EmployeeDto(e.getId(), e.getName(), e.getDepartment()))
                .collect(toList());
        System.out.println(result);
    }
}
