package com.nit.practice_2025_All;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class AllStreamPractice {

    public static void main(String[] args) {

        /*
        STRING LENGTH EQUAL
         */

        List<String> list=List.of("abc","ghi","lkg");
        final int length =list.get(0).length();
        boolean result=list.stream().allMatch(s->s.length()==length);
        System.out.println(result);


        /*
        CONTAINS VOWELS
         */
        final List<String> vowels = List.of("sky", "try", "why", "apple");
        final List<String> collect = vowels.stream().filter(s ->
                s.matches(".*[aeiouAEIOU].*")).collect(Collectors.toList());
        System.out.println(collect);


         /*
        SUM OF ODD NUMBERS
         */
        final List<Integer> integers = List.of(1, 3, 5, 7, 9);
        final int sum = integers.stream().filter(n -> n % 2 != 0)
                .mapToInt(s -> Integer.valueOf(s)).sum();
        System.out.println(sum);

        /*
        FIRST NON REPEATED NUMBER
         */
        final List<Integer> firstNonRepeat = List.of(4, 5, 6, 4, 5, 7);
        final Optional<Integer> first = firstNonRepeat.stream().filter
                (s -> Collections.frequency(firstNonRepeat, s)
                        == 1).distinct().findFirst();
        System.out.println(first.get());


        /*
        Duplicate Element
         */

        final List<Integer> duplicate = List.of(1, 2, 3, 2, 4, 3, 5);
        final List<Integer> collect1 = duplicate.stream().filter(s ->
                Collections.frequency(duplicate, s) > 1).distinct().collect
                (Collectors.toList());
        System.out.println(collect1);

        /*
         CHARACTER FREQUENCY
         */
        String str="java";
        final String[] split = str.split("");
        final Map<String, Long> collect2 = Arrays.stream(split).
                collect(Collectors.groupingBy(Function.identity(),
                        LinkedHashMap::new, Collectors.counting()));
        System.out.println(collect2);


        /*
        SECOND HIGHEST NUMBER
         */
        final List<Integer> integers1 = List.of(10, 20, 30, 40);
        final Optional<Integer> first1 =integers1.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
        System.out.println(first1.get());


        /*
        STRING"S GROUPED BY LENGTH
         */

        final List<String> strings = List.of("one", "two", "three", "four");
        final Map<Integer, List<String>> collect3 = strings.stream().collect(Collectors.groupingBy(String::length, Collectors.toList()));
        System.out.println(collect3);


       /*
        DESCENDING ORDER
       */
        final List<Integer> integers2 = List.of(5, 1, 9, 3);
        final List<Integer> sorted = integers2.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(sorted);


        /*
        NUMBERS STARTING WITH ONE
         */

        final List<Integer> integers3 = List.of(10, 15, 23, 19, 45);
        final List<Integer> collect4 = integers3.stream().map(n -> String.valueOf(n)).
                filter(s -> s.startsWith("1")).
                map(st -> Integer.valueOf(st)).
                collect(Collectors.toList());
        System.out.println(collect4);

        /*
        EVEN ODD PARTITION
         */

        final List<Integer> integers4 = List.of(1, 2, 3, 4, 5);
        final Map<Boolean, List<Integer>> collect5 = integers4.stream()
                .collect(Collectors.groupingBy(n -> n % 2 == 0));
        System.out.println(collect5);

        /*
        COUNT WORDS
         */

        String s="java is java and stream is powerful";
        final LinkedHashMap<String, Long> collect6 = Arrays.stream(s.split(" ")).
                collect(Collectors.groupingBy(Function.identity(), LinkedHashMap
                        ::new, Collectors.counting()));
        System.out.println(collect6);

        /*
        REMOVE NULLS
         */

        final List<String> collect7 = Stream.of("a", null, "b", null, "c").
                filter(ss -> ss != null).collect(Collectors.toList());
        System.out.println(collect7);


        /*
        MAX VALUE
         */
        final List<Integer> integers5 = List.of(12, 45, 67, 23);
        final OptionalInt max = integers5.stream().mapToInt(sss -> Integer.valueOf(sss)).max();
        System.out.println(max.getAsInt());

        /*
        FLATTEN LIST
         */
        final List<List<Integer>> lists = List.of(List.of(1, 2), List.of(3, 4), List.of(5));
        final List<Integer> collect8 = lists.stream().flatMap(lis -> lis.stream()).collect(Collectors.toList());
        System.out.println(collect8);


        /*
        JOIN STRINGS
         */

        final List<String> join = List.of("Java", "Stream", "API");

        final String collect9 = join.stream().collect(Collectors.joining(" "));
        System.out.println(collect9);


        /*
        ALL POSITIVE CHECK
         */

        final List<Integer> integers6 = List.of(2, 4, 6, 8);
        final boolean allMatch = integers6.stream().allMatch(num -> num > 0);
        System.out.println(allMatch);

        /*
        ANY MATCH CONDITION
         */

        final List<Integer> integers7 = List.of(3, 7, 11, 14);
        final boolean b = integers7.stream().anyMatch(a -> a % 2 == 0);
        System.out.println(b);

        /*
        MOST FREQUENT ELEMENT
         */

        final List<Integer> integers8 = List.of(1, 2, 2, 3, 3, 3, 4);
        final Integer key = integers8.stream().collect(Collectors.groupingBy
                        (Function.identity(), Collectors.counting())).entrySet()
                .stream().sorted((k1, k2) ->
                        Math.toIntExact(k2.getValue() - k1.getValue())).findFirst().get().getKey();
        System.out.println(key);

        /*
        MAP ELEMENT TO LENGTH
         */
        final List<String> strings1 = List.of("java", "spring");
        final Map<String, Integer> collect10 = strings1.stream().
                collect(Collectors.toMap(sb -> sb,String::length,
                        (existing, duplicatee) -> existing));
        System.out.println(collect10);

        /*
        MIXED DUPLICATE WITH ORDER
         */

        final List<Integer> integers9 = List.of(5, 3, 5, 2, 3, 1, 2);
        final List<Integer> collect11 = integers9.stream().filter(i -> Collections.
                frequency(integers9, i) > 1).distinct().collect(Collectors.toList());
        System.out.println(collect11);

        //FIRST NON REPEATING CHARACTER

        String st="swiss";
        final Optional<Character> first2 = st.chars().mapToObj(d -> d).collect(Collectors.groupingBy
                        (s1 -> (char) Math.toIntExact(s1), Collectors.counting())).entrySet()
                .stream().sorted((t1, t2) -> Math.toIntExact
                        (t2.getValue() - t1.getValue())).map(y -> y.getKey()).findFirst();
        System.out.println(first2.get());



        /*
        SUM OF SQUARES EVEN ONLY
         */
     List<Integer> num=List.of(1, 2, 3, 4, 5);
        final Optional<Integer> reduce = num.stream().filter(n -> n % 2 == 0)
                .map(nm -> nm * nm).reduce((a, c) -> a + c);
        System.out.println(reduce.get());

    /*
    TOP 2 HIGHEST INTEGERS
     */
        final List<Integer> integers10 = List.of(10, 20, 20, 30, 40);
        final List<Integer> collect12 = integers10.stream().sorted(Comparator.reverseOrder()).limit(2).collect(Collectors.toList());
        System.out.println(collect12);

     /*
     LONGEST LENGTH STRING
      */
        final List<String> strings2 = List.of("java", "streams", "api", "learning");
        final List<String> collect13 = strings2.stream().sorted(Comparator.comparing(String::length)).collect(Collectors.toList());
        Collections.reverse(collect13);
        System.out.println(collect13.get(0));

     /*
     GROUPED BY FIRST CHARACTER
      */
        final List<String> fruits = List.of("apple", "ant", "bat", "ball");
        final Map<Character, List<String>> collect14 = fruits.stream().collect(Collectors.groupingBy(ch -> ch.charAt(0), Collectors.toList()));
        System.out.println(collect14);

        /*
        CHARACTER COUNT IGNORE CASE
         */
        String string="Java";
        final String[] split2 = string.split("");
        final List<String> list2 = Arrays.asList(split2);
        final LinkedHashMap<String, Long> collect15 = list2.stream().collect(Collectors.groupingBy(Function.identity(),
                LinkedHashMap::new, Collectors.counting()));
        System.out.println(collect15);

        /*
        SECOND LOWEST NUMBER
         */
        final List<Integer> integers11 = List.of(3, 1, 2, 4, 5);
        final Optional<Integer> first3 = integers11.stream().sorted().skip(1).findFirst();
        System.out.println(first3.get());

      /*
      REMOVE EMPTY OR NULL
       */

        final List<String> arrayList = new ArrayList();
        arrayList.add("java");arrayList.add("");arrayList.add(null);arrayList.add("stream");

        final List<String> collect16 = arrayList.stream().filter(sss -> sss != null && sss != "").collect(Collectors.toList());
        System.out.println(collect16);

        /*
        FIND NUMBERS > AVERAGE
         */

      List<Integer> numbers=  List.of(10, 20, 30, 40);
        final OptionalDouble average = numbers.stream().mapToInt(d -> Integer.valueOf(d)).average();
        final List<Integer> collect17 = numbers.stream().filter(v -> v > Double.valueOf(average.getAsDouble())).collect(Collectors.toList());
        System.out.println(collect17);

        /*
        FREQUENCY SORT
         */

        String test="programming";
        final String[] split3 = test.split("");
        final String collect18 = Arrays.stream(split3).collect(Collectors.groupingBy(
                        g -> g, Collectors.counting()))
                .entrySet().stream().sorted((q, r)
                        -> Math.toIntExact(r.getValue() - q.getValue())).map(
                        z -> z.getKey().repeat(z.getValue().
                                intValue())).collect(Collectors.joining(""));
        System.out.println(collect18);

        /*
        ALL ELEMENTS UNIQUE
         */

        final List<Integer> integers12 = List.of(1, 2, 3, 4);
        final boolean allMatch1 = integers12.stream().collect(Collectors
                .groupingBy(Function.identity(), Collectors.
                        counting())).entrySet().stream().allMatch(m -> m.getValue() == 1);
        System.out.println(allMatch1);

      /*
      PARTITION BY LENGTH
       */

        final List<String> partition = List.of("one", "three", "four", "hi");
        final Map<Boolean, List<String>> collect19 = partition.stream().collect(Collectors.groupingBy(
                x -> x.length() > 3, Collectors.toList()));
        System.out.println(collect19);

        /*
        FLATTEN AND REMOVE DUPLICATES
         */
        final List<List<Integer>> lists1 = List.of(List.of(1,2), List.of(2,3), List.of(3,4));
        final List<Integer> collect20 = lists1.stream().flatMap(r -> r.stream()).distinct().collect(Collectors.toList());
        System.out.println(collect20);

        /*
        JOIN WITH PREFIX AND SUFFIX
         */
        final List<String> joinPrefix = List.of("A", "B", "C");
        final String collect21 = joinPrefix.stream().
                collect(Collectors.joining(",", "\"[","]\""));
        System.out.println(collect21);

        /*
        MAX REPEATED CHARACTER
         */
        String yeah="success";
        final List<String> list3 = Arrays.asList(yeah.split(""));
        final Optional<Map.Entry<String, Long>> first4 = list3.stream().collect(Collectors.
                        groupingBy(Function.identity(), Collectors.counting())).entrySet()
                .stream().sorted((v1, v2) ->
                        Math.toIntExact(v2.getValue()) - Math.toIntExact
                                (v1.getValue())).findFirst();
        System.out.println(first4.get().getKey());

      /*
      SKIP THE FIRST TWO AND SUM
       */
        final List<Integer> integers13 = List.of(5, 10, 15, 20);
        final int sum1 = integers13.stream().skip(2).mapToInt(u -> Integer.valueOf(u)).sum();
        System.out.println(sum1);

      /*
      SORT BY LENGTH DESCENDING
       */

        final List<String> stringList = List.of("a", "bbb", "cc");
        final List<String> collect22 = stringList.stream().collect(Collectors.toMap(
                        se -> se, String::length))
                .entrySet().stream().sorted((a1, a2)
                        -> Math.toIntExact(a2.getValue() - a1.getValue())).map(w -> w.getKey()).collect(Collectors.toList());
        System.out.println(collect22);

      /*
      FIND MISSING NUMBER
       */

        List<Integer> list22= List.of(1, 2, 3, 4, 6,9,12,17);

        final int i1 = IntStream.rangeClosed(1, list22.size() + 1)
                .filter(i -> !list22.contains(i))
                .findFirst().orElse(-1);
        System.out.println(i1);


        /*
        FIND COMMON ELEMENTS IN TWO ARRAYS
         */
       List<Integer> arr1= List.of(1, 2, 3, 4);
        List<Integer> arr2= List.of(3, 4, 5, 6);
        final List<Integer> collect23 = arr1.stream().filter(a5 -> arr2.contains(a5)).collect(Collectors.toList());
        System.out.println(collect23);

        /*
        FIND ELEMENTS APPEARING EXACTLY ONCE
         */

        final List<Integer> integers14 = List.of(1, 2, 2, 3, 4, 4, 5);
        final List<Integer> collect24 = integers14.stream().filter(ee ->
                Collections.frequency(integers14, ee) == 1).collect(Collectors.toList());
        System.out.println(collect24);

        /*
        SUM AFTER REMOVING DUPLICATES
         */

        final List<Integer> integers15 = List.of(1, 2, 2, 3, 3, 4);
        final int sum2 = integers15.stream().distinct().mapToInt(ab -> ab).sum();
        System.out.println(sum2);

      /*
      STRING ENDING WITH ING
       */

        final List<String> games = List.of("playing", "played", "singing", "run");
        final List<String> ing = games.stream().filter(game -> game.endsWith("ing")).collect(Collectors.toList());
        System.out.println(ing);

        /*
        CONVERT INTEGER LIST TO STRING
         */

        final List<Integer> integers16 = List.of(10, 20, 30);
        final List<String> collect25 = integers16.stream().map(sss -> String.valueOf(sss)).collect(Collectors.toList());
        System.out.println(collect25);

        /*
        FIND NUMBERS BETWEEN 10 TO 50
         */
        final List<Integer> integers17 = List.of(5, 12, 45, 60,30);
        final List<Integer> collect26 = integers17.stream().filter(in -> in >= 10 && in <= 50).collect(Collectors.toList());
        System.out.println(collect26);

        /*
        FIND FIRST ELEMENT DIVISIBLE BY 3
         */
        final List<Integer> integers18 = List.of(5, 7, 9, 12, 15);
        final Optional<Integer> first5 = integers18.stream().filter(number -> number % 3 == 0).findFirst();
        System.out.println(first5.get());

        /*
        CONVERT LIST TO SET
         */

        final List<Integer> integers19 = List.of(1, 2, 2, 3, 3, 4);
        final Set<Integer> collect27 = integers19.stream().collect(Collectors.toSet());
        System.out.println(collect27);


        /*
        COUNT NUMBER"S GREATER THAN 25
         */

        final List<Integer> integers20 = List.of(10, 20, 30, 40, 50);
        final long count = integers20.stream().filter(num1 -> num1 > 25).count();
        System.out.println(count);

        /*
        FIND LAST ELEMENT
         */

        final List<Integer> integers21 = List.of(100, 200, 300, 400);
        int last = integers21.stream()
                .reduce((fi, second) -> second).orElseThrow();
        System.out.println(last);


        /*
        FIND STRINGS WITH LENGTH >4
         */
        final List<String> strings3 = List.of("java", "spring", "api", "stream");
        final List<String> collect29 = strings3.stream().filter(av -> av.length() > 4).collect(Collectors.toList());
        System.out.println(collect29);

        /*
        CONVERT TO UPPER CASE
         */

        final List<String> strings4 = List.of("java", "spring");
        final List<String> collect30 = strings4.stream().map(ak -> ak.toUpperCase()).collect(Collectors.toList());
        System.out.println(collect30);

        /*
        MULTIPLY ALL ELEMENTS BY 2
         */
        final List<Integer> integers22 = List.of(1, 2, 3);
        final List<Integer> collect31 = integers22.stream().map(an -> an * 2).collect(Collectors.toList());
        System.out.println(collect31);

        final List<Object> objects = List.of();
        System.out.println(objects.isEmpty());

      /*
      REMOVE NUMBERS LESS THAN 5
       */

        final List<Integer> integers23 = List.of(2, 5, 8, 1, 10);
        final List<Integer> collect32 = integers23.stream().filter(nn -> nn >= 5).collect(Collectors.toList());
        System.out.println(collect32);

        /*
        CONVERT LIST TO MAP (VALUE=SQUARE)
         */

        List<Integer> integers24 = List.of(1, 2, 3);
        LinkedHashMap<Integer, Integer> lkhm = new LinkedHashMap<>();
        integers24.stream().forEach(n -> lkhm.put(n, n * n));
        System.out.println(lkhm);

        /*
        MAXIMUM STRING LENGTH
         */
        final List<String> strings5 = List.of("a", "abcd", "abc");
        final long count1 = strings5.stream().max(Comparator.comparing(String::length)).get().chars().count();
        System.out.println(count1);

        /*
        REMOVE STRING CONTAINS DIGITS
         */

        final List<String> listOfStrings = List.of("abc", "a1b", "xyz","123");
        final List<String> collect33 = listOfStrings.stream().filter(xy -> xy.matches("[0-9]+")).collect(Collectors.toList());
        System.out.println(collect33);

        /*
        DESCENDING SORTING
         */

        final List<Integer> integers25 = List.of(3, 1, 4, 2);
        final List<Integer> sorted1 = integers25.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(sorted1);




    }
}
