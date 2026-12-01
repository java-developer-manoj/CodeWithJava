package com.nit.java8features.stream;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

public class Stream_Average {

	public static void main(String[] args) {
		
		List<Double> value=Arrays.asList(10d,20d,40d,70d);
		final OptionalDouble average = value.stream().mapToDouble(Double::doubleValue).average();
		System.out.println(average.getAsDouble());

	}

}
