package com.nit.java8features.stream_practice_2026;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingByDeptAndGenderCount {

    public static void main(String[] args) {
        List<Employee> employeeList= List.of(
                new Employee("Manoj","IT","Male"),
                new Employee("Bavvulu","IT","Female"),
                new Employee("Nithi","HR","Male"),
                new Employee("Maggy","HR","Female")
        );

        final Map<String, Map<String, Long>> collect = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.collectingAndThen(
                Collectors.toList(),
                employees -> employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()))

        )));
        System.out.println(collect);
    }
}
