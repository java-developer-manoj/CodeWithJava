package com.nit.enumexample;

public class MainMethodInsideEnum {

	public static void main(String[] args) {

		enum Week {
			SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY;
		}

		System.out.println(Week.SUNDAY);
	}

}
