package com.nit.java8features.stream;

import java.util.List;

public class Stream_PrintNumericStringsOnly {

	public static void main(String[] args) {

		List<String> list = List.of("abc", "1234", "hjk", "890");

		final List<String> list1 = list.stream().filter(s -> s.matches("[^0-9]+")).toList();

		final List<String> list2 = list.stream().filter(s -> s.matches("[a-z]+")).toList();
		System.out.println(list2);

	}

}
