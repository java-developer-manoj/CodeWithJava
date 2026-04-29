package com.nit.java8features.stream;

import java.util.List;
import java.util.stream.Collectors;

public abstract class Stream_Map {

	public static void main(String[] args) {

		List<Integer> li = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
		li.stream().filter(num -> num % 2 == 0).map(num -> num * num * num).forEach(System.out::println);

		List<String> list = List.of("Manoj", "Venkatesh", "Sai", "Jai", "Sheshi", "Praveen");
		list.stream().map(String::toUpperCase).forEach(System.out::println);

		List<String> collect = list.stream().filter(names -> names.startsWith("M")).map(String::toUpperCase)
				.collect(Collectors.toList());
		System.out.println(collect);


		
	}

}
