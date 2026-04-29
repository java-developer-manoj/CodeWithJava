package com.nit.java8features.stream;

import java.util.stream.Stream;

public class Stream_Count {

	public static void main(String[] args) {

		Stream<Integer>stream=Stream.of(1,4,3,2,4,5,6,7,8,9);
		long count=stream.count();
		System.out.println(count);
	
		
	}

}
