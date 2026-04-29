package com.nit.java8features.lambdaexpression;

@FunctionalInterface
interface StringLength {
	int length(String str);
}

public class LambdaExpressionWithReturnType {

	public static void main(String[] args) {

		StringLength s = String::length;
		int length = s.length("India");
		System.out.println(length);
	}

}
