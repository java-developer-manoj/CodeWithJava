package com.nit.java8features.stream;

import java.util.List;
import java.util.stream.Stream;

public class Stream_Concat_Of_TwoLists {

	public static void main(String[] args) {

		List<Integer> list1=List.of(12,45,67,87,99);
		List<Integer> list2=List.of(123,453,673,873,990);

		final List<Integer> integers = Stream.concat(list1.stream(), list2.stream()).toList();
		System.out.println(integers);

	}

}
