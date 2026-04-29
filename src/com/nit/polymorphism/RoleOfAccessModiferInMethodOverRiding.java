package com.nit.polymorphism;

class Shape{
	
	public void draw()
	{
		System.out.println("Shape");
	}
}
class Rectangle extends Shape{
	/*
	 * protected void draw()
	 *  {
	 *   System.out.println("Shape");
	 *  }
	 *  Error Because Super class method access modifier is public
	 *  whenever we override  a super class method in child class 
	 *  that child class method access modifier is equal or greater 
	 *  than super class method
	 */
}

public class RoleOfAccessModiferInMethodOverRiding {

	public static void main(String[] args) {

		
		
	}

}
