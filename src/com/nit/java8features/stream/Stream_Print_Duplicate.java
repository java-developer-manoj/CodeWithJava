package com.nit.java8features.stream;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Stream_Print_Duplicate {

	public static void main(String[] args) {

		List<Integer> list = List.of(1, 1, 2, 2, 3, 3, 4, 5, 6, 6, 7, 8, 9, 9);

		final List<Integer> collect = list.stream().filter(i -> Collections.frequency(list, i) > 1).distinct().toList();
		System.out.println(collect);
	}

}
