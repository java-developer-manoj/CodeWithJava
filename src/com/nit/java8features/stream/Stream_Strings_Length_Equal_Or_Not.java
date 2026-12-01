
package com.nit.java8features.stream;

import java.util.Arrays;
import java.util.List;

public class Stream_Strings_Length_Equal_Or_Not {

	public static void main(String[] args) {
		List<String> strings = Arrays.asList("abc","abc", "abc", "abc", "abc");

		final int length =strings.get(0).length();
		final boolean b = strings.stream().allMatch(s -> s.length() == length);
		System.out.println(b);

	}

}
