package com.nit.java8features.stream;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Stream_DropWhile {

	public static void main(String[] args) {



		/*
		it drop the values,if condition false ,it will not check remaining values,
		if true only,it will check the next and drop,otherwise it won't drop ,it will return same list
		 */
		Stream<Integer> stream=Stream.of(1,1,1,2,5,6,7,9,8);

		stream.dropWhile(num->num>2).forEach(System.out::println);
		
		System.out.println("--------------");
		stream = Stream.of(15, 8, 7, 9, 5, 6, 7, 8, 9, 10);
		stream.dropWhile(num -> num > 5).forEach(System.out::println);
	}

}
