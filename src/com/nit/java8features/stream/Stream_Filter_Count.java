package com.nit.java8features.stream;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Stream_Filter_Count {

	public static void main(String[] args) {
		Stream<String> stream = Stream.of("Manoj", "Nithin", "Venkatesh", "Sai", "Raju","Manoj");


		Map<String, Long> countMap = stream.collect(Collectors.groupingBy(Function.identity(),
				                     LinkedHashMap::new, Collectors.counting()));
		for(Map.Entry<String ,Long> dup: countMap.entrySet())
		{
			if(dup.getValue()>1){
				System.out.println(dup);
			}
		}


	}

}
