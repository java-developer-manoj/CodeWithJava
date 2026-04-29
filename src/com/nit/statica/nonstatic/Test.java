package com.nit.statica.nonstatic;

public class Test {

 static String name="Manoj";

	public static void main(String[] args) 
	{
		Integer a = Integer.valueOf(10);//1000x 10
		Integer b = a; //1000x   10// both point to same object

		a = a + 5;// int 15 ,Integer.valueOf(15);//2000x 15

		System.out.println(b); // 10
		System.out.println(a); // 15

	}
}
