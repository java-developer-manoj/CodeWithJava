package com.nit.java8features.stream;

import java.util.Arrays;
import java.util.List;

public class ArrayList_Stream_Conversion {

	public static void main(String[] args) {

		List<String> fruits=Arrays.asList("mango","apple","guava","banana");

		List<String> collect = fruits.stream().map(String::toLowerCase).filter(fru->fru.startsWith("a")).toList();
		collect.forEach(System.out::println);

	}

}
