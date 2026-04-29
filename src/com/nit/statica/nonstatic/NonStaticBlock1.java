package com.nit.statica.nonstatic;

/*
 * It is a special block in java which will be
 *  execute automatically at the  time creating the object.
 * 
 * The main purpose of non static block is to initialize the instance variable
 * 
 * The first line of constructor is reserved for this() or super() keyword
 * 
 * second line is reserved for non static block.
 * 
 * First all the instance block will be executed in the order
 * Then constructor will be executed.
 */
public class NonStaticBlock1 {

	public NonStaticBlock1() {
		System.out.println("constructor");
	}

	{
		System.out.println("Non-static block 1");
	}

	{
		System.out.println("Non-static block 2");
	}

	public static void main(String[] args) {
		NonStaticBlock1 nb = new NonStaticBlock1();
	}

}
