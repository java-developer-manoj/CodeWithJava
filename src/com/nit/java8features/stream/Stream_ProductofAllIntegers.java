package com.nit.java8features.stream;

import java.util.List;

public class Stream_ProductofAllIntegers {

	public static void main(String[] args) {

		List<Integer> li = List.of(1, 2, 4, 5);

		final Integer reduce = li.stream().reduce(1, (a, b) -> a * b);
		System.out.println(reduce);

		final Integer reduce1 = li.stream().reduce(0, Integer::sum);
		System.out.println(reduce1);
	}

}
