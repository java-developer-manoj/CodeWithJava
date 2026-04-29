package com.nit.controllstatements;

public class SwitchCase {

	/*
	 * Error because we can write switch case only inside method,constructor,static and
	 * non-static block
	 *  int a=10; switch(a) { case 10:System.out.println();
	 * default:System.out.println("default");
	 * 
	 * }
	 */

	public static void main(String[] args) {
		int a = 10;
		int s= switch (a){
			case 10->{
				System.out.println("hi");
				yield 20;
			}
			case 20->{
				System.out.println("hlo");
				yield 30;
			}
            default -> throw new IllegalStateException("Unexpected value: " + a);
        };
	}

}
