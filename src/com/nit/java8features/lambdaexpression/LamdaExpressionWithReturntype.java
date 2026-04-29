package com.nit.java8features.lambdaexpression;

@FunctionalInterface
interface Square {
	int area(int a, int b);
}

class LambdaExpressionWithReturntype {

	public static void main(String[] args) {

		Square s = (a, b) -> a * b;
		int area = s.area(12, 12);
		System.out.println(area);

	}

}
