package com.nit.java8features.stream_practice_2026;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class GroupByDeptAndEmp {
    public static void main(String[] args) {
        List<Employee> employeeList= List.of(
                new Employee("Manoj","IT",10000),
                new Employee("Nithin","IT",20000),
                new Employee("Venkatesh","HR",15000),
                new Employee("Raj","HR",25000),
                new Employee("Ajay","HR",30000)
        );
        final Map<String, String> collect = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.collectingAndThen(
                        Collectors.toList(),
                        employees ->
                                employees.stream().max(Comparator.comparing(Employee::getSalary)).get().getName()

                )
        ));
        System.out.println(collect);

    }
}
