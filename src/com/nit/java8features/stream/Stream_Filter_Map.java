package com.nit.java8features.stream;

import java.util.List;

public class Stream_Filter_Map {

	public static void main(String[] args) {

		List<Integer> li = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
		li.stream().filter(num -> num % 2 == 0).map(even -> even * 10).forEach(System.out::println);

	}

}
