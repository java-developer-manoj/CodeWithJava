package com.nit.java8features.strem_practice_2025;

import java.util.Comparator;
import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Employee {
    int age;
    String name;

    public Employee(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Employee{" + "age=" + age + ", name='" + name + '\'' + '}';
    }
}


public class SortByMultipleFields {
    public static void main(String[] args) {

        final List<Employee> employees = List.of(new Employee(22, "Manoj"), new Employee(23, "Nithin"), new Employee(22, "Venkatesh"), new Employee(25, "Rajkumar"));

        //for average
        final OptionalDouble average = employees.stream().mapToInt(Employee::getAge).average();
        final double v = average.orElse(0.0);
        System.out.println(v);

        //for sorting Ascending

        final List<Employee> collect = employees.stream().sorted(Comparator.comparing(Employee::getAge).thenComparing(Comparator.comparing(Employee::getName))).collect(Collectors.toList());
        System.out.println(collect);

        //for sorting descending

        final List<Employee> collect1 = employees.stream().sorted(Comparator.comparing(Employee::getAge).thenComparing(Comparator.comparing(Employee::getName)).reversed()).collect(Collectors.toList());
        System.out.println(collect1);




    }
}
