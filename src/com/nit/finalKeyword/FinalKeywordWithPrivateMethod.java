package com.nit.finalKeyword;

class Super {

	protected int a = 100;
	protected int b = 100;

	final private void calculate() {
		int mul = a * b;
		System.out.println(mul);
	}
}

class Sub extends Super {

	public void calculate() {
		int sum = a + b;
		System.out.println(sum);
	}
}

public class FinalKeywordWithPrivateMethod {

	public static void main(String[] args) {

		Sub s = new Sub();
		s.calculate();
	}

}
