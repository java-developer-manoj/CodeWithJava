package com.nit.enumexample;

enum Numbers {

	ONE {

		@Override
		public String toString() {
			return "This is One";
		}

	},

	TWO {

		@Override
		public String toString() {
			return "This is Two";
		}

	};


}

public class EnumWithInnerClass {

	public static void main(String[] args) {

		System.out.println(Numbers.ONE);
		System.out.println(Numbers.TWO);

	}

}
