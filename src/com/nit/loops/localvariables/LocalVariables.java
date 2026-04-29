/*
 * Local Variable
 * --------------
 * **if a variable is declared inside the method is called a Local variable
 * 
 * we can't use local variable out side of the method
 * 
 * local variable must initialize before its use otherwise it throws compilation error
 * 
 * local variable doesn't support any access modifier except final keyword
 */
package com.nit.loops.localvariables;

public class LocalVariables {
	
	public static void main(String[] args) {
		
		 int a=10;//valid
		System.out.println(a);
		
		final int e=10;//valid
		System.out.println(e);
		/*
		 * int z;
		 *  System.out.println(z); Error
		 */
		
		
		/* Compilation Errors
		 * ------------------
		 * public int a=10; 
		 * private int b=20; 
		 * protected int c=30; 
		 * default int d=40;
		 */
	}

}
