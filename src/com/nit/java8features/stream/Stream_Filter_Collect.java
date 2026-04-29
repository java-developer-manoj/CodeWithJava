package com.nit.java8features.stream;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Stream_Filter_Collect {

	public static void main(String[] args) {
		Stream<Integer> stream = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
		System.out.println("Even Numbers By Using filter() with Foreach Loop");
		//stream.filter(num -> num % 2 == 0).forEach(even -> System.out.println(even));
		//List<Integer> list = stream.filter(num -> num % 2 == 0).collect(Collectors.toList());
		//System.out.println("Even Numbers By Using filter() with Collectors.toList() :" + list);

		Set<Integer> set = stream.filter(num -> num % 2 == 1).collect(Collectors.toSet());
		System.out.println("Odd Numbers By Using filter() with Collectors.toSet() :" + set);

	}

}
