package com.techbaata.streams.model;

public final class Employee {
    private final int id;
    private final String name;
    private final String department;
    private final long salary;
    private final int age;

    public Employee(int id, String name, String department, long salary, int age) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public long getSalary() {
        return salary;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return name;
    }
}
