package com.nit.polymorphism;

class I{
	
	
	public void m1(Integer a)
	{
		System.out.println("Integer");
	}
	public void m1(String s)
	{
		System.out.println("String");
	}
	
	
}
public class MethodOverLoading_10 {

	public static void main(String[] args) {

		I i=new I();
		/* i.m1(null);ambiguity*/
		

	}

}
