package com.nit.polymorphism;

class D{
	
	
	public void m1(int a)
	{
		System.out.println("int");
	}
	public void m1(Integer a)
	{
		System.out.println("Integer");
	}
	public void m1(int ...a)
	{
		System.out.println("float");
	}
	
	
	
}
public class MethodOverLoading_6 {

	public static void main(String[] args) {

		D d=new D();
		d.m1(15);

	}

}
