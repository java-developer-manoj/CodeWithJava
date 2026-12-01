package com.nit.java8features.stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static java.util.Map.Entry.comparingByValue;

record Jober(String department, String name, double salary) {
}

public class TestStream {

    public static void main(String[] args) {

        List<Jober> jobers = List.of(
                new Jober("HR", "A", 5000),
                new Jober("HR", "B", 7000),
                new Jober("IT", "C", 8000),
                new Jober("IT", "D", 6000),
                new Jober("IT", "E", 8000));

        /*
         * First Non-Repeating Character
         */


        String str="aabbccddeffg";

        final String key = Arrays.stream(str.split("")).
                collect(Collectors.groupingBy(
                        Function.identity(), LinkedHashMap::new, Collectors.counting())).entrySet()
                .stream().filter(s -> s.getValue() == 1).findFirst().get().getKey();

        System.out.println(key);

        /*
         *Flatten & Sort Descending
         */

        List<Integer> list1=Arrays.asList(3,5,1);
        List<Integer> list2=Arrays.asList(2,5,7);
        List<Integer> list3=Arrays.asList(8,1,9);
        final List<Integer> collect7 = Arrays.asList(list1, list2, list3).stream().flatMap(ss -> ss.stream()).sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(collect7);

        /*
        *Duplicates with Frequency
        */

        final List<Integer> integers1 = List.of(1, 2, 3, 2, 4, 5, 1, 6, 3, 3);

        final List<Map.Entry<Integer, Long>> collect8 = integers1.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(a -> a.getValue() > 1).collect(Collectors.toList());
        System.out.println(collect8);

        /*
         *Partition Even/Odd and Sum
         */

        final List<Integer> integers2 = List.of(10, 15, 20, 25, 30);
        final Map<Boolean, List<Integer>> collect9 = integers2.stream().collect(Collectors.groupingBy(n -> n % 2 == 0));
        System.out.println(collect9);

        /*
         *Find Top 3 Frequent Words
         */
        final List<String> stringList = List.of("java", "python", "java", "c", "java", "python", "c", "c", "c");

        final List<Map.Entry<String, Long>> collect10 = stringList.stream().collect(Collectors.groupingBy(Function.identity(),
                Collectors.counting())).entrySet().stream().sorted(Map.Entry.<String,Long>comparingByValue().reversed()).limit(3).collect(Collectors.toList());
        System.out.println(collect10);

        /*
         *Convert List to Map (Handle Duplicate Keys)
         */

        List<String> list0 = List.of("A=1", "B=2", "A=3");

//        final R collect4 = list0.stream().collect(Collectors.toMap(
//                s -> s.charAt(0)
//        ));




        /*
         *Merge Two Maps (Sum Values for Same Key)
         */
        Map<String, Integer> map1 = Map.of(
                "A", 1,
                "B", 2
        );

        Map<String, Integer> map2 = Map.of(
                "A", 3,
                "C", 4
        );

        Map<String, Integer> aa =
                Stream.concat(
                                map1.entrySet().stream(),
                                map2.entrySet().stream()
                        )
                        .collect(Collectors.toMap(
                                Map.Entry::getKey,
                                Map.Entry::getValue,
                                Integer::sum
                        ));

        System.out.println(aa);


        /*
         *Find All Anagram Groups
         */

        final List<String> ss = List.of("eat", "tea", "tan", "ate", "nat", "bat");
        final Collection<List<String>> values = ss.stream().collect(Collectors.groupingBy(s -> {
            final char[] charArray = s.toCharArray();
            Arrays.sort(charArray);

            return new String(charArray);


        })).values();

        System.out.println(values);



        /*
         *Detect Palindromes and Group by Length
         */

        final List<String> palindrome = List.of("madam", "racecar", "apple", "level", "noon");

        final Map<Integer, List<String>> collect3 = palindrome.stream().filter(TestStream::palindromeCheck).collect(Collectors.groupingBy(
                String::length,
                Collectors.toList()

        ));
        System.out.println(collect3);


        /*
         * Find All Unique Pairs with a Given Sum
         */

        List<Integer> integerList = List.of(1, 2, 3, 4, 5);
        int target = 6;


        final List<String> pairs = IntStream.range(0, integerList.size() - 1)
                .boxed()
                .flatMap(i ->
                        IntStream.range(i + 1, integerList.size())
                                .filter(j -> integerList.get(i) + integerList.get(j) == target)
                                .mapToObj(j -> "(" + integerList.get(i) + "," + integerList.get(j) + ")")
                ).toList();


        System.out.println(pairs);

        /*
         *Group by First Character and Highest Occurrence String
         */

        List<String> strings = List.of("apple", "ant", "banana", "bat", "ball");

        final Map<Character, String> collect5 = strings.stream().collect(Collectors.groupingBy(s -> s.charAt(0),
                Collectors.collectingAndThen(
                        Collectors.toList(),
                        sa -> sa.stream().max(Comparator.comparing(String::length)).get()
                )));
        System.out.println(collect5);







        /*
         * Max salary employees names on each department
         */
        final Map<String, String> collect = jobers.stream().collect(Collectors.groupingBy(Jober::department,
                Collectors.collectingAndThen(
                        Collectors.toList(),
                        j -> j.stream().max(Comparator.comparing(Jober::salary)).get().name()

                )

        ));

        System.out.println(collect);

      /*
       Filter employees whose salary equals department max salary
       */

        final Map<String, Double> collect1 = jobers.stream().collect(Collectors.groupingBy(Jober::department,
                Collectors.collectingAndThen(
                        Collectors.toList(),
                        j -> j.stream().max(Comparator.comparing(Jober::salary)).get().salary()
                )

        ));


        /*
         * Find Employee Names Having Maximum Salary in Each Department
         */
        final Map<String, List<String>> collect2 = jobers.stream()
                .collect(Collectors.groupingBy(
                        Jober::department,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                j -> j.stream()
                                        .filter(dept -> collect1.get(dept.department())
                                                .equals(dept.salary()))
                                        .map(Jober::name)
                                        .toList()
                        )
                ));

        System.out.println(collect2);

          /*
           *Multi-Level Aggregation
           */

        Map<String, Map<String, Object>> results =jobers
                .stream()
                        .collect(Collectors.groupingBy(
                                Jober::department,
                                Collectors.teeing(
                                        Collectors.averagingDouble(Jober::salary),
                                        Collectors.counting(),
                                        (avg, count) -> Map.of(
                                                "avg",  avg,
                                                "count", count
                                        )
                                )
                        ));

        System.out.println(results);


        /*
         * Longest Employee Name Length by Department
         */


        List<Jober> employees = List.of(
                new Jober("IT", "Alex", 5000),
                new Jober("IT", "John", 6000),
                new Jober("HR", "Sam", 4000),
                new Jober("HR", "Christopher", 3000)
        );
        final Map<String, Integer> collect6 = employees.stream().collect(Collectors.groupingBy(Jober::department,LinkedHashMap::new,
                Collectors.collectingAndThen(
                        Collectors.toList(),
                        j -> j.stream().map(Jober::name).max(Comparator.comparing(String::length)).map(String::length).get().intValue()

                )
        ));
        System.out.println(collect6);

    }

   static  boolean palindromeCheck(String s){
        int i = s.length() / 2;
        return  IntStream.rangeClosed(0,i).
                allMatch(j->s.charAt(j)==s.charAt(s.length()-j-1));
    }

}
