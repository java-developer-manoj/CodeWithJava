package com.nit.java.basics.literals.wrapper;

public class Byte_Short_Int_Long_DataTypes {

	public static void main(String[] args) {

		/*
		 * Byte Range -128 to 127
		 *------------------------
		 *  byte b=128; error
		 *  byte b=-129;error
		 *
		 */
		
		/*Short range -32768 to 32767
		 * 
		 */
		int i=356;
		byte bbb=(byte)i;
		System.out.println(bbb);//100 because the total range of byte is 256(-128 to 127)
		// internally what it will do if value exceed that limit it will do like 356%256
		// so the reminder is 100 so that value will print

		byte c = (byte) 180;
		System.out.println(c);

		short s = 120;
		byte b = (byte) s; // Explicit type casting [Chance of data loss]
		System.out.println("value "+b);

		byte x = (byte) 127L;
		System.out.println("x value  = " + x);

		long l = 29L;
		System.out.println("l value  = " + l);

		int y = (int)18L;
		System.out.println("y value  = " + y);

		float fff=100.045f;
		int aa=(int)fff;
		System.out.println(aa);//100
		
		// var args
		var a=12;
		byte b1=(byte)a;
		System.out.println(b1);
		
		final int q=127;
		byte z= q;
		System.out.println(z);
		
		
		byte m=20;
		byte n=10;
		/* byte sum=m+n;Error */
		/* byte m1=-m; Error*/
		
		short k=4678;
		short p=4356;
		/* short sum=k+p; Error*/
		
		/* short k1=-k; Error*/

		int ccc=90;
		char cc=(char)ccc;
		System.out.println(cc);


		char c8='A';
		byte bb=(byte)c8;
		System.out.println(bb);
	}
}
