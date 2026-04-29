package com.nit.polymorphism;

class H{
	
	
	public void m1(int a,float b)
	{
		System.out.println("int-float");
	}
	public void m1(float a,int b)
	{
		System.out.println("float-int");
	}
	
	
}
public class MethodOverLoading_9 {

	public static void main(String[] args) {

		H a=new H();
		/*
		 * a.m1(15,23);Error
		 */
		a.m1(10.0f, 10);
		
	}

}
