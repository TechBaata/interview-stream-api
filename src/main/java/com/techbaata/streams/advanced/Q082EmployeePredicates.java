package com.techbaata.streams.advanced;

import com.techbaata.streams.model.Employee;
import java.util.List;

import static com.techbaata.streams.model.Samples.employees;

/**
 * 82. Check whether employees satisfy a condition.
 * Sample input: employees()
 * Expected output: any=true, all=true, none=true
 * Complexity: O(n) worst-case time, O(1) space.
 * Edge cases: Empty inputs yield false for anyMatch and true for allMatch and noneMatch.
 */
public final class Q082EmployeePredicates {
    private Q082EmployeePredicates() {
    }

    public static void main(String[] args) {
        List<Employee> input = employees();
        boolean any = input.stream().anyMatch(e -> e.getSalary() > 90_000);
        boolean all = input.stream().allMatch(e -> e.getAge() >= 18);
        boolean none = input.stream().noneMatch(e -> e.getSalary() < 0);
        System.out.println("any=" + any + ", all=" + all + ", none=" + none);
    }
}
