package com.nit.java8features.strem_practice_2025;

import java.util.*;
import java.util.stream.Collectors;

class Employeee{

   Integer id;
   String name;
   String department;
   Double salary;

    public Employeee(Integer id, String name, String department,Double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary=salary;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public Double getSalary( ) {
        return salary;
    }




    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Employeee{" +
                "id=" + id +
                ", Name='" + name + '\'' +
                ", Department='" + department + '\'' +
                ", Salary='" + salary + '\'' +
                '}';
    }
}


public class TopSalaryEmployeesByDepartment {

    public static void main(String[] args) {

         List<Employeee> employeees = List.of(
                new Employeee(1, "Manoj", "IT", 50000D),
                new Employeee(2, "Nithin", "IT", 60500D),
                new Employeee(3, "Venkatesh", "NON-IT", 75000D),
                new Employeee(4, "Rajkumar", "NON-IT", 58000D),
                new Employeee(5, "Ajay", "MEDICAL", 599800D),
                new Employeee(6, "Kittu", "MEDICAL", 874747D)
        );
        final Map<String, Double> collect = employeees.stream().collect(Collectors.groupingBy(
                Employeee::getDepartment, Collectors.summingDouble(Employeee::getSalary)
        ));

        System.out.println(collect);
    }

}
