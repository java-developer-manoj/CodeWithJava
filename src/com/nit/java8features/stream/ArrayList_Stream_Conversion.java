package com.nit.java8features.stream;

import java.util.Arrays;
import java.util.List;

public class ArrayList_Stream_Conversion {

	public static void main(String[] args) {

		List<String> fruits=Arrays.asList("mango","apple","guava","banana");

		final List<String> list = fruits.stream().filter(s -> s.startsWith("a")).toList();
		System.out.println(list);
	}

}
