package com.nit.finalKeyword;

public class BlankFinalVariableWithAllTheConstructor {

	
	/*
	 *if in case if we not initialize in any one
	 * of the constructor it generates compilation error

	 */
	final int a;

	public BlankFinalVariableWithAllTheConstructor() {
		this.a = 100;
	}

	public BlankFinalVariableWithAllTheConstructor(int a) {
		this.a = a;
	}
	
	public  BlankFinalVariableWithAllTheConstructor(long a) {
		this.a=(int)a;
	}

	public static void main(String[] args) {

		
		BlankFinalVariableWithAllTheConstructor bvc=new BlankFinalVariableWithAllTheConstructor();
		System.out.println(bvc.a);
		
		BlankFinalVariableWithAllTheConstructor bvc1=new BlankFinalVariableWithAllTheConstructor(200);
		System.out.println(bvc1.a);
		
		BlankFinalVariableWithAllTheConstructor bvc2=new BlankFinalVariableWithAllTheConstructor(200456789);
		System.out.println(bvc2.a);

	}

}
