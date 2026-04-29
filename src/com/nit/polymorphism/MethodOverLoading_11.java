package com.nit.polymorphism;

class J{
	
	
	public void m1(int ...a)
	{
		System.out.println("int");
	}
	public void m1(char ...a)
	{
		System.out.println("char");
	}
	
	
}
public class MethodOverLoading_11 {

	public static void main(String[] args) {

		J a=new J();
		a.m1();

	}

}
