package com.nit.logics;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class LocalDateFormatter {

	public static void main(String[] args) {

		LocalDate localDate = LocalDate.now();
		DateTimeFormatter pattern = DateTimeFormatter.ofPattern("dd-MMM-YYYY");
		String format = localDate.format(pattern);
		System.out.println(format);
	}

}
