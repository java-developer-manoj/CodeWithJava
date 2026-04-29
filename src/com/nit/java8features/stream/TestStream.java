package com.nit.java8features.stream;

import javax.print.attribute.IntegerSyntax;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

record Jober(String department, String name, double salary) {
}

public class TestStream {

    public static void main(String[] args) {


        /*
         * Max salary employees names on each department
         */

        List<Jober> jobers = List.of(
                new Jober("HR", "A", 5000),
                new Jober("HR", "B", 7000),
                new Jober("IT", "C", 8000),
                new Jober("IT", "D", 6000),
                new Jober("IT", "E", 8000));

        final Map<String, Double> collect = jobers.stream().collect(
                Collectors.groupingBy(Jober::department, Collectors.collectingAndThen(
                        Collectors.toList(),
                        joberss -> joberss.stream().max(Comparator.comparing(Jober::salary)).get().salary()
                )));


        final Map<String, List<String>> output = jobers.stream().collect(
                Collectors.groupingBy(Jober::department,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                joberss -> joberss.stream().filter(
                                        jober -> collect.get(jober.department())
                                                == jober.salary()).map(Jober::name).toList()
                        ))
        );

        System.out.println(output);



        /*
           First Non-Repeating
         */

        String input = "aabbccddeffg";

        final String key = Arrays.stream(input.split("")).
                collect(Collectors.groupingBy(Function.identity(),
                        LinkedHashMap::new, Collectors.counting())).entrySet()
                .stream().sorted(Map.Entry.comparingByValue()).findFirst().get().getKey();
        System.out.println(key);

        List<List<Integer>> list = List.of(
                List.of(3, 5, 1),
                List.of(2, 5, 7),
                List.of(8, 1, 9)
        );

        final List<Integer> list1 = list.stream().flatMap(Collection::stream).sorted(Comparator.reverseOrder()).toList();
        System.out.println(list1);


            /*
              Duplicates with frequency
             */
        List<Integer> duplicateList = List.of(1, 2, 3, 2, 4, 5, 1, 6, 3, 3);
        final List<Map.Entry<Integer, Long>> duplicates = duplicateList.stream().collect(Collectors.groupingBy(
                        Function.identity(), LinkedHashMap::new, Collectors.counting())).entrySet()
                .stream().filter(s -> s.getValue() > 1).toList();
        System.out.println(duplicates);


        /*
        Partition with Sum
         */

        List<Integer> partition = List.of(10, 15, 20, 25, 30);

        final Map<Boolean, Integer> collect1 = partition.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0,

                Collectors.collectingAndThen(
                        Collectors.toList(),
                        numbers -> numbers.stream().mapToInt(Integer::intValue).sum()

                )
        ));

        System.out.println(collect1);

        /*
        String Length With String Name
         */

        List<String> stringList = List.of("a", "ab", "abc", "abcd", "ab", "abcde");

        final Map<Integer, String> collect2 = stringList.stream().collect(Collectors.toMap(
                String::length,
                Function.identity(),
                (original, duplicate) -> original

        ));
        System.out.println(collect2);


         /*
         Find Top 3 Frequent Words
          */

        List<String> words = List.of("java", "python", "java", "c", "java", "python", "c", "c", "c");

        final List<String> limit = words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream().map(Map.Entry::getKey).limit(3).toList();

        System.out.println(limit);


        /*
        Merge Two Maps (Sum Values for Same Key)
         */
        Map<String, Integer> map1 = Map.of("A", 1, "B", 2);
        Map<String, Integer> map2 = Map.of("A", 3, "C", 4);;

        Map<String, Integer> result = Stream.concat(
                        map1.entrySet().stream(),
                        map2.entrySet().stream()
                )
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        Integer::sum
                ));

        System.out.println(result);


        /*
           Find All Anagram Groups
         */

        List<String> anagramWords = List.of("eat", "tea", "tan", "ate", "nat", "bat");



        Collection<List<String>> values = anagramWords.stream()
                .collect(Collectors.groupingBy(word -> {
                    char[] chars = word.toCharArray();
                    Arrays.sort(chars);
                    return new String(chars);
                })).values();

        System.out.println(values);


         /*                
            Detect Palindromes and Group by Length
          */

        List<String> palindromeList = List.of("madam", "racecar", "apple", "level", "noon");



        final Map<Integer, List<String>> collect3 = palindromeList.stream().filter(
                TestStream::palindromeCheck).collect(Collectors.groupingBy(String::length, LinkedHashMap::new,
                Collectors.toList()));

        System.out.println(collect3);


        /*
        Convert List to Map (Handle Duplicate Keys)
         */
        List<String> listToMap = List.of("A=1", "B=2", "A=3");

        final Map<Character, Integer> collect4 = listToMap.stream().collect(Collectors.toMap(
                s -> s.charAt(0),
                s -> s.charAt(s.length() - 1) - 48,
                Integer::sum

        ));
        System.out.println(collect4);

        /*
        Sliding window sum size 3
         */

        List<Integer> slidingWindow = List.of(1, 2, 3, 4, 5);
        int windowSize = 3;

        final List<Integer> sumList = IntStream.rangeClosed(0, slidingWindow.size() - windowSize)
                .mapToObj(i -> slidingWindow.subList(i, i + windowSize)
                        .stream().
                        mapToInt(Integer::intValue)
                        .sum()
                ).toList();

        System.out.println(sumList);


    /*
     Group Words by Sorted Character Signature
     */

        List<String> wordsList = List.of("abc", "bca", "cab", "xyz", "zyx");
        final Map<String, List<String>> map = wordsList.stream().collect(Collectors.groupingBy(word ->
        {
            final char[] charArray = word.toCharArray();
            Arrays.sort(charArray);
            return new String(charArray);
        }));
        System.out.println(map);

        /*
          Find All Pairs with Given Sum
         */
        List<Integer> integerList = List.of(1, 2, 3, 4, 5);
        int target = 6;


        final List<String> pairs =
                IntStream.range(0, integerList.size() - 1)
                        .boxed()
                        .flatMap(i ->
                                IntStream.range(i + 1, integerList.size())
                                        .filter(j -> integerList.get(i) + integerList.get(j) == target)
                                        .mapToObj(j -> "(" + integerList.get(i) + "," + integerList.get(j) + ")")
                        )
                        .toList();

        System.out.println(pairs); // Output: [(1,5), (2,4)]




       /*
        Complex: Multi-Level Aggregation
       */
        List<Jober> emp = List.of(
                new Jober("IT", "A", 5000),
                new Jober("IT", "B", 6000),
                new Jober("HR", "C", 4000),
                new Jober("HR", "D", 3000)
        );

        final Map<String, Map<String, Object>> res = emp.stream()
                .collect(Collectors.groupingBy(
                        Jober::department,
                        Collectors.teeing(
                                Collectors.averagingDouble(Jober::salary),
                                Collectors.counting(),
                                (avg, count) -> Map.of("avg", avg.longValue(), "count", count)

                        )
                ));


        System.out.println(res);

        /*
        Grouping by highest string length  and key as first character
         */

        List<String> strings = List.of("apple", "ant", "banana", "bat", "ball");

        final Map<Character, String> collect5 = strings.stream().collect(Collectors.groupingBy(s -> s.charAt(0),
                Collectors.collectingAndThen(
                        Collectors.toList(),
                        l -> l.stream().collect(Collectors.groupingBy(
                                s -> s, Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey()
                )
        ));
        System.out.println(collect5);


        List<Jober> employees = List.of(
                new Jober("IT", "Alex", 5000),
                new Jober("IT", "John", 6000),
                new Jober("HR", "Sam", 4000),
                new Jober("HR", "Christopher", 3000)
        );

        final Map<String, Integer> collect6 = employees.stream().collect(Collectors.groupingBy(Jober::department,LinkedHashMap::new,
                Collectors.collectingAndThen(

                        Collectors.toList(),

                        empl -> empl.stream().max(Comparator.comparing(
                                j -> j.name().length())).get().name().length()

                )

        ));

        System.out.println(collect6);


    }

    public static boolean palindromeCheck(String s) {
        return IntStream.range(0,s.length()/2).
                allMatch(i-> s.charAt(i)==s.charAt(s.length()-i-1))   ;
    }

}
