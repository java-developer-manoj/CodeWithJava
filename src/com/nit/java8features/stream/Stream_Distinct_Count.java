package com.nit.java8features.stream;

import java.util.stream.Stream;

public class Stream_Distinct_Count {

	public static void main(String[] args) {

		long count1 = Stream.of("Ravi", "Raju", "Manoj", "Nithin", "Manoj").count();

		long count2 = Stream.of("Ravi", "Raju", "Manoj", "Nithin", "Manoj")
				.distinct()
				.count();

		System.out.println(count2);
		System.out.println(count1 - count2);


	}

}
