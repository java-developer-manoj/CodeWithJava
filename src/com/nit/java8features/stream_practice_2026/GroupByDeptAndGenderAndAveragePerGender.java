package com.nit.java8features.stream_practice_2026;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByDeptAndGenderAndAveragePerGender {
    public static void main(String[] args) {
        List<Employee> employeeList= List.of(
                new Employee("Manoj","IT",10000,"Male"),
                new Employee("Nithin","IT",20000,"Male"),
                new Employee("Bavvulu","IT",30000,"Female"),
                new Employee("Maggy","HR",40000,"Female")
        );

        final Map<String, Map<String, Double>> collect = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.collectingAndThen(
                        Collectors.toList(),

                        employees -> employees.stream().collect(Collectors.groupingBy(Employee::getGender, LinkedHashMap::new, Collectors.averagingDouble(Employee::getSalary)))


                )
        ));
        System.out.println(collect);

    }
}
