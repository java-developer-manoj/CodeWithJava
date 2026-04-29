package com.nit.decimalformat;

import java.text.DecimalFormat;

public class DecimalFormatDemo {

	public static void main(String[] args) {

		int num=123456;
		DecimalFormat decimalFormat= new DecimalFormat("0.00");
		final String format = decimalFormat.format(num);
		System.out.println(format);
	}

}
