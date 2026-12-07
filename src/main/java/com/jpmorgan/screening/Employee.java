package com.jpmorgan.screening;


import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class Employee {
    private final int age;
    private final String name;
    Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }

    String getName() {
        return name;
    }

    public static Optional<Employee> getOldestEmployee(List<Employee> employeeList, long position) {
        return Optional.ofNullable(employeeList)
                .orElse(Collections.emptyList())
                .stream()
                .sorted((a, b) -> b.age - a.age ) //Collections.reverseOrder(Comparator.comparing(Employee::getAge))
                .skip(position - 1)
                .findFirst();
    }
}
