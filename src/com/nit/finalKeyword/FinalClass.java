package com.nit.finalKeyword;

/*
 * if we define a class with final keyword inheritance is not possible.
 * 
 * we can't inherit or extend final class.
 * 
 */

final class A{
	
	
 final int a=100;
	
	public A(){
		/* a=200; If we declare a variable with final keyword variable re-initialization is not possible*/
	}
}

/*
 * class B extends A{
 * 
 * }
 * 
 * Compilation Error
 * ------------------
 * we can't inherit or extend final class A
 */


public  class FinalClass {

	public static void main(String[] args) {
		A aa=new A();
		System.out.println(aa.a);
	}

}
