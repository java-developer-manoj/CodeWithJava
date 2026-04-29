package com.nit.abstraction;

interface Calculator {

	void doSum(int a, int b);

	void doMul(int a, int b);

	void doSub(int a, int b);

	void doDiv(int a, int b);

}

class Calculate implements Calculator {

	@Override
	public void doSum(int a, int b) {

		int sum = a + b;
		System.out.println("Sum is :" + sum);

	}

	@Override
	public void doMul(int a, int b) {
		int mul = a * b;
		System.out.println("Mul is :" + mul);
	}

	@Override
	public void doSub(int a, int b) {
		int sub = a - b;
		System.out.println("Sub is :" + sub);
	}

	@Override
	public void doDiv(int a, int b) {
		int div = a / b;
		System.out.println("Div is :" + div);
	}

}

public class Interface1 {

	public static void main(String[] args) {
		Calculator c = new Calculate();
		c.doDiv(100, 20);
		c.doMul(20, 5);
		c.doSum(15, 15);
		c.doSub(41, 25);
	}

}
