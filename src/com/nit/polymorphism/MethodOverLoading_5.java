package com.nit.polymorphism;

class C{
	public void m1(int a)
	{
		System.out.println("int");
	}
	public void m1(char a)
	{
		System.out.println("char");
	}
		
}
public class MethodOverLoading_5 {

	public static void main(String[] args) {

		C c=new C();
		c.m1(15);

	}

}
