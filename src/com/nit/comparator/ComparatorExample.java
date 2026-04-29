package com.nit.comparator;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student{
    int studentId;
    String studentName;

    public Student(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", studentName='" + studentName + '\'' +
                '}';
    }
}

class SortingById implements Comparator<Student>
{
    @Override
    public int compare(Student o1, Student o2) {
        int idCompare = Integer.compare(o1.studentId, o2.studentId);

        if (idCompare != 0) {
            return idCompare;   // different IDs → sort by ID
        }

        // IDs same → sort by name
        return o1.studentName.compareTo(o2.studentName);
    }
}


class SortingByName implements Comparator<Student>
{
    @Override
    public int compare(Student o1, Student o2) {
        return o1.studentName.compareTo(o2.studentName);
    }
}


public class ComparatorExample {
    public static void main(String[] args) {

        String str="Manoj";

        final String substring= str.substring(2);//start from 2nd index and updto end
        System.out.println(substring);

        final String substring1 = str.substring(2,5);//index of 2 to < 5
        System.out.println(substring1);



        final List<Student> students = Arrays.asList(new Student(1, "Manoj"),
                new Student(5, "Ajith"),
                new Student(2, "Venky"),
                new Student(6, "Raju"),
                new Student(5, "Ajay"),
                new Student(3, "Kittu"));

        System.out.println("Sorting By Id If Id Same By Name : ");
        Collections.sort(students, new SortingById());
//        System.out.println("Sorting By Name : ");
//        Collections.sort(students,new SortingByName());
        System.out.println(students);

    }
}
