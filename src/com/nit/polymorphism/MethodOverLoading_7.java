package com.nit.polymorphism;

class F{
	
	
	public void m1(Integer a)
	{
		System.out.println("Integer");
	}
	public void m1(Long a)
	{
		System.out.println("long");
	}
	public void m1(float a)
	{
		System.out.println("float");
	}
	
	public void m1(int... a)
	{
		System.out.println("boolean");
	}
	
}
public class MethodOverLoading_7 {

	public static void main(String[] args) {

		F f=new F();
		f.m1(15);

	}

}
