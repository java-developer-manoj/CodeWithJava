package com.nit.java8features.stream;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Stream_FrequencyOfEachString {

	public static void main(String[] args) {

		String str = "Iam java java Iam C C hello";
		final String[] split = str.split(" ");
		final Map<String, Long> collect = Arrays.stream(split).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println(collect);
	}
}
