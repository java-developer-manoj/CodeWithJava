package com.nit.inheritance;

/*
 * If both super classes are containing same method names
 *  that time our jvm will confuse which super class 
 *  method will be called so it is an ambiguity issue
 */
class Boy {

	public void heart() {

	}

}

class Girl {

	public void heart() {

	}

}

/*
 * class Human extends Boy,Girl{
 * 
 * public void heart() 
 * { 
 * super.m1();
 *  }
 * 
 * }
 */

public class MultipleInheritance1 {

	public static void main(String[] args) {

		/*
		 * Human h=new Human(); h.heart();
		 */
	}

}
