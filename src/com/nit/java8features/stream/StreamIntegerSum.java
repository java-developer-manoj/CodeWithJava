package com.nit.java8features.stream;

import java.util.stream.Stream;

public class StreamIntegerSum {

	public static void main(String[] args) {
		Stream<Integer>stream=Stream.of(1,3,5,7,9);
		
		int sum = stream.mapToInt(i->i).sum();
		System.out.println(sum);
	}

}
