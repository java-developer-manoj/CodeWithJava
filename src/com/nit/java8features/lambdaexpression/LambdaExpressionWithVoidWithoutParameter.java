package com.nit.java8features.lambdaexpression;

@FunctionalInterface
interface Demo {
	void demo();
}

public class LambdaExpressionWithVoidWithoutParameter {

	public static void main(String[] args) {

		Demo d1 = () -> System.out.println("demo Method without curly braces!!");
		d1.demo();

		Demo d2 = () -> {
			System.out.println("Demo method with curly braces");
		};
		d2.demo();
	}

}
