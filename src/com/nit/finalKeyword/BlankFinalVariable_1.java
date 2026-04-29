package com.nit.finalKeyword;

public class BlankFinalVariable_1 {

	/*Blank Final Variable
	 * -------------------
	 * 
	 * if a final variable not initialized at the time
	 *  of variable declaration then it is called blank 
	 *  final variable.
	 *  
	 *  default constructor is not initialize the  final variable with default value.
	 *  
	 *  programmer responsible to initialize final variable in  3 places
	 *  1.At the time of declaration
	 *  2.instance block
	 *  3.constructor
	 *  
	 *  
	 *  if we have more than one constructor we must and should initialize the final variable in all the constructors
	 */
	
	/* final int a; */
	public static void main(String[] args) {

		BlankFinalVariable_1 c =new BlankFinalVariable_1();
		/*
		 * System.out.println(c.a);
		 */
	}

}
