package com.nit.enumexample;

enum Month {
	JANUARY, FEBRAURY, MARCH, APRIL, MAY, JUNE;
}

public class EnumInsideClassOutsideClassInsideMethod {

	enum Color {
		RED, WHITE, BLACK, BLUE, PINK;
	}

	public static void main(String[] args) {

		enum Week {
			SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY;
		}
		System.out.println(Month.JANUARY);
		System.out.println(Color.RED);
		System.out.println(Week.SUNDAY);
	}

}
