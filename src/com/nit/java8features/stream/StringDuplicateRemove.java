package com.nit.java8features.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class StringDuplicateRemove {

	public static void main(String[] args) {

		
		
		String str="apple banana apple mango banana guava";
		String[] split = str.split(" ");
		ArrayList<String> list=new ArrayList<String>(Arrays.asList(split));
		List<String> collect = list.stream().filter(s->Collections.frequency(list,s)>1).distinct().collect(Collectors.toList());
		System.out.println(collect);
	}

}
