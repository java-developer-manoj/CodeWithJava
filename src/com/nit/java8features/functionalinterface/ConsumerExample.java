package com.nit.java8features.functionalinterface;

import java.util.function.Consumer;

/*It is a predefined functional interface which is available in java.util.function
 * 
 * this class will take only one T type as a argument 

 *this method will take T type as a parameter
 *
 *return type of this method is void
 *
 *the method name is accept
 * 
 * 
 */
public class ConsumerExample {

	public static void main(String[] args) {

		Consumer<Integer> c = (value) -> {

			if (value < 100)
				System.out.println(value + " is less than 100");
			else
				System.out.println(value+" is greater than 100");
		};

		c.accept(90);
	}

}
