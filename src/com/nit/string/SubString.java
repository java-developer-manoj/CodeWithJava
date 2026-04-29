package com.nit.string;

import java.util.Arrays;

public class SubString {

	public static void main(String[] args) {

      String str="Ameerpet";
	  char []ch={'A','m','e','e','r','p','e','t'};
	  String str1= Arrays.toString(ch);

	  System.out.println(str==str1);//

		String str2="Hyd";
		String str3="Hyd";
		System.out.println(str2==str3);//

		String s4="Raidurg";
		String s5=new String("Raidurg");
		System.out.println(s4==s5);//


		String s6="m"+"n"+'c'+'l';
		String s7="mncl";
		System.out.println(s6==s7);//

		String s8="A";
		s8+="B";
		s8+='C';
		String s9="ABC";

		System.out.println(s8==s9);//




	}

}
