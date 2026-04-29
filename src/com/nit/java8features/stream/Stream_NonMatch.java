package com.nit.java8features.stream;

import java.util.stream.Stream;

public class Stream_NonMatch {

	public static void main(String[] args) {

	Stream<Integer>stream=Stream.of(1,3,5,7,9,10);
	
	
	boolean noneMatch = stream.noneMatch(number->number%2==0);

	if(noneMatch)
	{
	System.out.println("There are no even numbers!");
	}
	else {
		System.out.println("Atleast one even number is there!");
	}
	}

}
