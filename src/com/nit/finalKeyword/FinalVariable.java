package com.nit.finalKeyword;


/* If we declare a variable with final keyword variable
 *  re-initialization is not possible*/

public class FinalVariable {

private final int a=100;
	
	public FinalVariable(){
		/*
		 * a=200; compilation error
		 */
	}
	public static void main(String[] args) {

		FinalVariable fv=new FinalVariable();
		System.out.println(fv.a);
		
	}

}
