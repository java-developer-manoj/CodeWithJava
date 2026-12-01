package com.nit.java8features.stream_practice_2026;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class SecondHighestEmployeeSalary {

    public static void main(String[] args) {


        List<Employee> employeeList= List.of(
                new Employee("Manoj","IT",50000,"Male",23),
                new Employee("Nithin","IT",80000,"Male",24),
                new Employee("Venkatesh","NON-IT",35000,"Male",24),
                new Employee("Raj","NON-IT",45000,"Male",24),
                new Employee("Ajay","HR",30000,"Male",24),
                new Employee("Saraswathi","IT",55000,"Female",26),
                new Employee("Shoaib","IT",43000,"Male",25),
                new Employee("Arun","IT",72000,"Male",27),
                new Employee("Jay","IT",44000,"Male",25),
                new Employee("Karthik","HR",24000,"Male",23),
                new Employee("Anwar","HR",24000,"Male",24),
                new Employee("Nandini","NON-IT",50000,"Female",24)
        );

        /*
        Find the first employee whose salary is greater than 50,000.
         */

        final String name = employeeList.stream().max(Comparator.comparing(Employee::getSalary)).get().getName();
        System.out.println(name);

        /*
        Group employees by department and count employees in each department.
         */

        final Map<String, Long> collect1 = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        System.out.println(collect1);

         /*
          . Find the average salary of all employees
          */

        final OptionalDouble average = employeeList.stream().mapToDouble(Employee::getSalary).average();
        System.out.println(average.getAsDouble());


        /*
        Find the average salary department-wise.
         */
        final Map<String, Double> collect2 = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(collect2);


        /*
        Find the total salary department-wise.
         */

        final Map<String, Double> collect3 = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.summingDouble(Employee::getSalary)));
        System.out.println(collect3);

        /*
         Check if any employee has a salary greater than 75,000.
         */

        final boolean b = employeeList.stream().anyMatch(employee -> employee.getSalary() > 75000);
        System.out.println(b);


        /*
        Check if all employees have salaries greater than 40,000.
         */
        final boolean allMatch = employeeList.stream().allMatch(e -> e.getSalary() > 45000);
        System.out.println(allMatch);


        /*
         Check if no employee has a salary less than 30,000.
         */

        final List<String> list = employeeList.stream().filter(e -> e.getSalary() < 30000).map(Employee::getName).toList();
        System.out.println(list);


        /*
        Find the sum of all employee salaries.
         */

        final double sum = employeeList.stream().mapToDouble(Employee::getSalary).sum();
        System.out.println(sum);


        /*
        Find the highest salary among employees.
         */

        final double salary = employeeList.stream().max(Comparator.comparing(Employee::getSalary)).get().getSalary();
        System.out.println(salary);

       /*
       . Find the top 2 highest-paid employees.
        */

        final List<Employee> list1 = employeeList.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).limit(2).toList();
        System.out.println(list1);

        /*
        Find the names of the top 2 highest-paid employees.
         */

        final List<String> list2 = employeeList.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).limit(2).map(Employee::getName).toList();
        System.out.println(list2);


        /*
        Group employee names by department.
         */

        final Map<String, List<String>> collect4 = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.collectingAndThen(Collectors.toList(),
                        emp -> emp.stream().map(Employee::getName).toList()
                )));

        System.out.println(collect4);


        /*
        Find the department with the highest average salary.
         */

        final String department = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)))
                .entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();

        System.out.println(department);


       /*
       Print the department name along with its highest average salary.
        */

        final Map<String, Double> collect5 = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(collect5);



    /*
    Find the department with the highest total salary payout.
     */

        final String key = employeeList.stream().collect(Collectors.groupingBy(
                Employee::getDepartment, Collectors.summingDouble(Employee::getSalary)

        )).entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();
        System.out.println(key);


      /*
       Find the second-highest salary among employees.
       */

        final double salary1 = employeeList.stream().max(Comparator.comparing(Employee::getSalary)).get().getSalary();
        System.out.println(salary1);

        /*
        Find the employee with the second-highest salary.
         */
        final double salary2 = employeeList.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).skip(1).findFirst().get().getSalary();
        System.out.println(salary2);

     /*
     Find the highest-paid employee in each department.
      */
        final Map<String, String> collect6 = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.collectingAndThen(Collectors.toList(),
                        employees -> employees.stream().max(Comparator.comparing(Employee::getSalary)).get().getName()


                )

        ));

        System.out.println(collect6);

    /*
    Find the highest salary in each department.
     */

        final Map<String, Double> list3 = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.collectingAndThen(
                        Collectors.toList(),
                        employees -> employees.stream().max(Comparator.comparing(Employee::getSalary)).get().getSalary()

                )

        ));
        System.out.println(list3);



          /*
          Find the highest salary in each department descending within each department.
           */
        final List<Map.Entry<String, Double>> list4= employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment,
                Collectors.collectingAndThen(
                        Collectors.toList(),
                        employees -> employees.stream().max(Comparator.comparing(Employee::getSalary)).get().getSalary()

                )

        )).entrySet().stream().sorted(Map.Entry.<String, Double>comparingByKey().reversed()).toList();

        System.out.println(list4);


        /*
        Group employees department-wise and sort them by salary in descending order.
         */


        final Map<String, List<String>> collect = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment,

                Collectors.collectingAndThen(Collectors.toList(),
                        employees -> employees.stream().sorted(Comparator.comparing(Employee::getName).reversed()).map(Employee::getName).toList()

                )
        ));

        System.out.println(collect);


        /*
        Group employees by department and return employee names sorted by salary
         */

        final Map<String, List<String>> collect7 = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment,

                Collectors.collectingAndThen(Collectors.toList(),
                        employees -> employees.stream().sorted(Comparator.comparing(Employee::getSalary)).map(Employee::getName).toList()

                )
        ));

        System.out.println(collect7);

    /*
    Group employees by department and return the employee with the highest salary in
     */

        final Map<String, String> collect8 = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment,

                Collectors.collectingAndThen(
                        Collectors.toList(),

                        employees -> employees.stream().max(Comparator.comparing(Employee::getSalary)).get().getName()


                )
        ));

        System.out.println(collect8);


     /*
     Convert grouped department-wise highest salary employees into a formatted list output
      */

        final List<String> list5 = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment,

                Collectors.collectingAndThen(
                        Collectors.toList(),

                        employees -> employees.stream().max(Comparator.comparing(Employee::getSalary)).get().getName()


                )

        )).entrySet().stream().map(Map.Entry::getValue).toList();

        System.out.println(list5);

        
        Integer array[]={10,9,201,9,10,2,2,36,33,18,10,2,2,1,91,22,72,84,44,95,45,5,66,5444,44,4,33,22};

        final List<Integer> integers = Arrays.stream(array).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(num -> num.getValue() > 1).map(Map.Entry::getKey).toList();
        System.out.println(integers);


        final List<Integer> integers1 = Arrays.stream(array).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(num -> num.getValue() == 1).map(Map.Entry::getKey).toList();
        System.out.println(integers1);


        /*
        Sort employees by salary in ascending order using Streams.
         */
        final List<Employee> list6 = employeeList.stream().sorted(Comparator.comparing(Employee::getSalary)).toList();
        System.out.println(list6);

        /*
        Sort employees by salary in descending order using Streams.
         */
        final List<Employee> list7 = employeeList.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).toList();
        System.out.println(list7);


        /*
        Find the highest-paid employee from the HR department.
         */
        final String hr = employeeList.stream().filter(emp -> emp.getDepartment().equals("HR")).max(Comparator.comparing(Employee::getDepartment)).get().getName();
        System.out.println(hr);

       /*
       Find the average of even numbers in an array using Streams.
        */

        final OptionalDouble average1 = Arrays.stream(array).filter(n -> n % 2 == 0).mapToInt(Integer::intValue).average();
        System.out.println(average1.getAsDouble());

        /*
        Count employees department-wise using groupingBy().
         */
        final Map<String, Long> collect9 = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        System.out.println(collect9);

        /*
        Filter employees by department/location and sort them alphabetically.
         */

        final List<String> list8 =  employeeList.stream().sorted(Comparator.comparing(Employee::getDepartment)).map(Employee::getName).toList();
        System.out.println(list8);

        /*
        Find the frequency of employee names using
         */

        final Map<String, Long> collect10 = employeeList.stream().collect(Collectors.groupingBy(Employee::getName, Collectors.counting()));
        System.out.println(collect10);


        /*
        Extract only numeric characters from an alphanumeric char array {'a','1','b','2','c','3','d','4'} using Streams.
         */

       Character character[]= {'a','1','b','2','c','3','d','4'};

        final List<Character> list9 = Arrays.stream(character).filter(Character::isDigit).toList();
        System.out.println(list9);

        /*
        Count the occurrence of each character "hello world" in a string using Streams.
         */

        String str="hello world";
        final Map<String, Long> collect11 = Arrays.stream(str.split("")).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting()));
        System.out.println(collect11);

       /*
       Find the sum of all elements in an array using Streams.
        */

        final int sum1 = Arrays.stream(array).mapToInt(Integer::intValue).sum();
        System.out.println(sum1);


        /*
           Find even numbers from a list and multiply them by 2 using Streams.
         */

        final List<Integer> integers2 = Arrays.stream(array).filter(n -> n % 2 == 0).map(n -> n * 2).toList();
        System.out.println(integers2);

        /*
        Count the occurrence of each word in a string “hello world hello java” using Streams.
         */

        String s= "hello world hello java";
        final Map<String, Long> collect12 = Arrays.stream(s.split(" ")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect12);

        /*
        Find common elements from three lists using Streams.
         */

        final List<Integer> integers3 = List.of(31, 14, 22, 99);
        final List<Integer> integers4 = List.of(31, 4, 25, 55);
        final List<Integer> integers5 = List.of(31, 4, 25, 55);

        List<Integer> commonElements = integers3.stream()
                .filter(integers4::contains)
                .filter(integers5::contains)
                .collect(Collectors.toList());

        System.out.println(commonElements);

        /*
        Convert a numeric string to an integer without using parsing APIs.
         */

        String numericString = "12345";

        int number = numericString.chars()
                .map(c -> c - 48)
                .reduce(0, (a, x) -> a * 10 + x);

        System.out.println(number);

        /*
          Find the first occurrence/index of a character ‘o’ in a string “hello world”.
         */

        String occurance="hello world";

        final Integer i1 = IntStream.range(0, occurance.length())
                .boxed()
                .filter(i -> occurance.charAt(i) == 'o')
                .findFirst().get();
        System.out.println(i1);

        /*
        Partition numbers into even and odd groups using partitioningBy().
         */

        final Map<Boolean, List<Integer>> collect13 = Arrays.stream(array).collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println(collect13);


        List<String> strings=new ArrayList<>();
        strings.add("Java");
        strings.add("Python");
        strings.add("Spring");
        strings.add("SpringBoot");
        strings.add("Microservices");
        strings.add("Postgres");

        final String s1 = strings.stream().max(Comparator.comparing(String::length)).get();
        System.out.println(s1);


        /*
        Sort employees by salary in descending order.
         */
        final List<String> list10 = employeeList.stream().sorted(Comparator.comparing(Employee::getSalary)).map(Employee::getName).toList();
        System.out.println(list10);

        /*
        Flatten a nested list using flatMap().
         */

        final List<List<Integer>> lists = List.of(List.of(31, 14, 22, 99), List.of(31, 4, 25, 55), List.of(31, 4, 25, 55));

        final List<Integer> integers6 = lists.stream().flatMap(Collection::stream).toList();
        System.out.println(integers6);

        /*
        Sort characters of a string “TOPIC” alphabetically using Streams.
         */

        String str1="TOPIC";
        final String collect14 = Arrays.stream(str1.split("")).sorted().collect(Collectors.joining(""));
        System.out.println(collect14);

        /*
          Find duplicate characters in a string ‘APPLEET’ using Streams.
         */

        String ss="APPLEET";
        final List<String> list11 = Arrays.stream(ss.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(e -> e.getValue() > 1).map(Map.Entry::getKey).toList();
        System.out.println(list11);

        /*
          Sort words in a string “bb ddd aa cc aaa” alphabetically using Streams.
         */

        String sss="bb ddd aa cc aaa";
        final List<String> list12 = Arrays.stream(sss.split("")).filter(m->!m.equals(" ")).sorted().toList();
        System.out.println(list12);

    }
}
