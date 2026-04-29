package com.nit.java8features.stream;

import java.util.List;

public class Stream_ProductofAllIntegers {

	public static void main(String[] args) {

		List<Integer> li = List.of(1, 2, 4, 5);

		Integer product = li.stream().reduce(1,(a,b)->a*b);
		System.out.println(product);
		
		Integer sum = li.stream().reduce(0,(a,b)->a+b);
		System.out.println(sum);
		
	}

}
