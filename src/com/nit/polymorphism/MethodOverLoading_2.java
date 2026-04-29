package com.nit.polymorphism;

class Super {

	public void m1() {
		System.out.println("Super class m1");
	}

	public double m1(double d) {
		return d;
	}

}

class Sub extends Super {

	public int m1(int a) {
		System.out.println("integer");
		return a;
	}

	public String m1(String name) {
		return name;
	}

}

public class MethodOverLoading_2 {

	public static void main(String[] args) {

		Sub s = new Sub();
		s.m1();
		final double m1 = s.m1(10);
		int m2 = s.m1(20);
		String m3 = s.m1("Hello");
		System.out.println(m1);
		System.out.println(m2);
		System.out.println(m3);

	}

}
