package com.nit.string;

public class StringTheory {

	public static void main(String[] args) {

		/*
		 * String
		 *  ------ 
		 *  String is collection of characters. String can hold alpha
		 * numeric values. String enclosed with double quotes. we can create String
		 * object by using Three ways
		 *
		 * String objects are immutable .If we try to modify string object they are not
		 * modified because string objects are unchangeable
		 * 
		 * If we try to modify string object it will create new object in separate
		 * memory.
		 * 
		 * whenever we create an object by using string literal internally intern()
		 * method will invoke to place the string object into string constant pool.
		 * 
		 * Whenever we create an object by using string literal it will create object in
		 * heap memory .
		 * 
		 * Whenever we create a String object by using String literal first jvm will
		 * verify the string constant fool if the string object is available or not ..if
		 * it is available in scp it will not create new object the old object will be
		 * referred by all new references variable.
		 * 
		 * So in SCP area we can't have duplicate objects.
		 * 
		 * String s1="Ameerpet"; String s2=new String("Ameerpet");
		 * char[] ch={'A','m','e','e','r','p','e','t'};
		 * 
		 */

		/*
		 * Why Strings are immutable
		 * ------------------------
		 * 
		 * String objects are referred by multiple reference variables if any one of the
		 * reference variable will be  the original string object then for all the remaining 
		 * reference variable which are referring to the same string object will loss the original
		 * value so strings are immutable. 
		 * 
		 * 
		 */

	}

}
