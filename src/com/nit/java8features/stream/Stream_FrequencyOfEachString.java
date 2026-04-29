package com.nit.java8features.stream;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Stream_FrequencyOfEachString {

	public static void main(String[] args) {

		String str = "Iam java java Iam C C hello";
		String[] split = str.split(" ");

		Map<String, Long> collect = Arrays.stream(split)
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

		for (Entry<String, Long> s : collect.entrySet()) {

				System.out.println(s);
		}

		/*
		 * System.out.println(collect);
		 * 
		 * List<Integer> list = List.of(11, 22, 1, 143, 12, 1342, 1890, 231, 6513, 186,
		 * 1345, 32, 2, 21, 111, 1);
		 * 
		 * List<Integer> ds = list.stream().map(String::valueOf).filter(st ->
		 * st.startsWith("1")).map(Integer::parseInt) .distinct().sorted((n1, n2) -> n2
		 * - n1).collect(Collectors.toList()); System.out.println(ds);
		 */
	}

}
