package com.nit.java8features.lambdaexpression;

@FunctionalInterface
interface Calculation{
	void addition(int a,int b);
}


public class LambdaExpressionWithVoidWithParameters {

	public static void main(String[] args) {
		
		Calculation c1=(a,b)->System.out.println(a+b);
		c1.addition(10, 20);
	}

}
