package com.nit.java8features.stream;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Stream_Print_Duplicate {

	public static void main(String[] args) {

		List<Integer> list = List.of(1, 1, 2, 2, 3, 3, 4, 5, 6, 6, 7, 8, 9, 9);
		final List<Map.Entry<Integer, Long>> collect = list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
				.entrySet().stream().filter(s -> s.getValue() > 1).collect(Collectors.toList());
		System.out.println(collect);

	}

}
