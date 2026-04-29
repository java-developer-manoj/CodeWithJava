package com.nit.polymorphism;

class A{
	
	
	public void m1(int a)
	{
		System.out.println("int");
	}
	public void m1(long a)
	{
		System.out.println("long");
	}
	public void m1(float a)
	{
		System.out.println("float");
	}
	
	public void m1(boolean a)
	{
		System.out.println("boolean");
	}
	
}
public class MethodOverLoading_3 {

	public static void main(String[] args) {

		A a=new A();
		a.m1(15);

	}

}
