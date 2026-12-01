package com.nit.java8features.stream;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class Stream_FlatMap {

	public static void main(String[] args) {

		List<String> list1 = Arrays.asList("A", "B", "C");
		List<String> list2 = Arrays.asList("D", "E", "F");
		List<String> list3 = Arrays.asList("G", "H", "I");
		final List<List<String>> list = Arrays.asList(list1, list2, list3);
		final List<String> collect = list.stream().flatMap(s -> s.stream()).collect(Collectors.toList());
		System.out.println(collect);
	}

}
