package com.nit.java8features.stream;

import java.util.List;

public class Stream_Intersection_Of_TwoLists {

	public static void main(String[] args) {

		List<String> list1 = List.of("apple", "banana", "mango", "orange");
		List<String> list2 = List.of("apple", "guava", "mango", "orange");
		list1.stream().filter(list2::contains).forEach(System.out::println);

	}

}
