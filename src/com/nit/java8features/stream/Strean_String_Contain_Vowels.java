package com.nit.java8features.stream;

import java.util.List;
import java.util.stream.Collectors;

public class Strean_String_Contain_Vowels {

	public static void main(String[] args) {

		List<String> list = List.of("Manoj", "Nithin", "Vamshi", "aio","ffff");

		List<String> collect = list.stream().filter(s -> s.matches(".*[aeiouAEIOU].*")).collect(Collectors.toList());
		System.out.println(collect);

	}

}
