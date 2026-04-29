package com.nit.enumexample;

/*
 * In order declare universal truth java software people has provide
 * enum keyword from java 1.5 version.
 * 
 * Every enum must be separated with , at end ; is optional
 * 
 * Enum constants are by default public static final
 * 
 * we can write enum inside,outside of the class and inside the method also.
 * 
 * By default enum class extends java.lang.Enum so enum can't extends 
 * any class and enum by default final so we cannot extend enum
 * 
 * The first line of the enum is reserved for enum constant.
 * 
 * In the second line we can write method and constructor but end of the enum ; is compulsary.
 * 
 *Every constant is an object type of enum
 *
 *we can write only private constructor,public ,protected not allowed.
 *
 *At the time of compilation every enum contains one static method called values() added by the compiler.
 *and return type of this method enum array.
 *
 *we can find out the order position of enum by using ordinal() method ,the order position starts from 0,
 *return type of this method int.
 * 
 */

/*
INSIDE IMPLEMENTATION



final class Universal extends Enum<Universal> {

    public static final Universal SUMMER;
    public static final Universal RAINY;
    public static final Universal WINTER;
    public static final Universal SPRING;

    static {
        SUMMER = new Universal("SUMMER", 0);
        RAINY  = new Universal("RAINY", 1);
        WINTER = new Universal("WINTER", 2);
        SPRING = new Universal("SPRING", 3);
    }

}

 */
enum Universal {

	SUMMER("Arun"), RAINY, WINTER, SPRING;

	public String name;
	 Universal(String name) {
		this.name=name;
	}

	Universal() {

	}

	static {
		System.out.println("static block");
	}

	{
		System.out.println("non-static block");
	}

	public void m1() {
		System.out.println("non-static method");
	}

	public static void m2() {
		System.out.println("static method");
	}
	
}

public class Enum {
	public static void main(String[] args) {

		String spring = Universal.SUMMER.name;
		System.out.println(spring);

		Universal.m2();
//		spring.m1();
	}
}
