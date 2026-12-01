package com.nit.java8features.stream_practice_2026;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@AllArgsConstructor
@NoArgsConstructor
@Data
class Employee  {
    private String name;
    private String department;
    private double salary;
    private String gender;
    private int age;

    public Employee(String name,  String department,double salary) {
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    public Employee(String name,  String department,String gender) {
        this.name = name;
        this.gender = gender;
        this.department = department;
    }

    public Employee(String name,  int age,double salary) {
        this.name = name;
        this.salary = salary;
        this.age = age;
    }

    public Employee(String name, String department,  double salary,String gender) {
        this.name = name;
        this.department = department;
        this.gender = gender;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public String getGender() {
        return gender;
    }

    public int getAge() {
        return age;
    }
}

public class GroupingByDeptAndAvg {
    public static void main(String[] args) {

        List<Employee> employeeList= List.of(
                new Employee("Manoj","IT",10000),
                new Employee("Nithin","IT",20000),
                new Employee("Venkatesh","HR",15000),
                new Employee("Raj","HR",25000),
                new Employee("Ajay","HR",30000)
        );

        final Map<String, Double> collect = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(collect);

    }
}
