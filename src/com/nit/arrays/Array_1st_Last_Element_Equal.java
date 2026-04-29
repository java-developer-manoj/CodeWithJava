package com.nit.arrays;

import java.util.ArrayList;
import java.util.List;

public class Array_1st_Last_Element_Equal {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 22, 5, 56, 32, 63, 66, 6, 1 };
		boolean result = firstLastEquals(arr);
		System.out.println(result);

		List<Integer> i=new ArrayList<>();

		i.add(10);
		i.forEach(System.out::println);

	}

	public static boolean firstLastEquals(int arr[]) {
		if (arr.length >= 1) {
			if (arr[0] == arr[arr.length - 1])
				return true;
			else
				return false;

		} else {
			return false;
		}
	}
}
