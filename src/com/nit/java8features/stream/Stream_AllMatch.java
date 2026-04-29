package com.nit.java8features.stream;
import java.util.ArrayList;
import java.util.List;

public class Stream_AllMatch {

	public static void main(String[] args) {
		List<Integer> num=new ArrayList<>(List.of(10,30,40,20,20,30,40,40,50,6,60));
		final boolean b = num.stream().allMatch(n-> n % 2 == 0);
		System.out.println(b);
	}

}
