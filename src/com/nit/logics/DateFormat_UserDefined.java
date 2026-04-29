package com.nit.logics;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateFormat_UserDefined {

	public static void main(String[] args) {

	     String str ="2024-12-21";
	     
	       DateTimeFormatter pattern = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	       LocalDate date = LocalDate.parse(str,pattern);
	       DateTimeFormatter ofPattern = DateTimeFormatter.ofPattern("dd MMM YYYY");
	       String format = date.format(ofPattern);
	       System.out.println(format);
	}

}
