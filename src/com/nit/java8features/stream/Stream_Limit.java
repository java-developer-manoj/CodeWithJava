package com.nit.java8features.stream;

import java.util.List;

public class Stream_Limit {

	public static void main(String[] args) {

		List<Integer> list = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
		list.stream().limit(4).forEach(System.out::println);

	}

}
