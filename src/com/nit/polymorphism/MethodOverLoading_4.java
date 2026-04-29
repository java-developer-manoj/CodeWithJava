package com.nit.polymorphism;

class B{
	
	
	public void m1(int a)
	{
		System.out.println("int");
	}
	
	public void m1(float a)
	{
		System.out.println("float");
	}
	
	
	
}
public class MethodOverLoading_4 {

	public static void main(String[] args) {

		B b=new B();
		b.m1(15);

	}

}
