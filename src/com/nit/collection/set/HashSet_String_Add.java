package com.nit.collection.set;

import java.util.HashSet;

public class HashSet_String_Add {

	public static void main(String[] args) {

		HashSet<String> hs = new HashSet<String>();
		
		hs.add("Hyderabad");
		hs.add("Mancherial");
		hs.add("Ameerpet");
		hs.add("Vizag");
		hs.add(null);
		
		hs.forEach(System.out::println);
		 boolean b = hs.add("Vizag"); 
		 System.out.println(b); 
		 /* If we try to add
		 * duplicate it will return false
		 * System.out.println(b);//false
		 */

	}

}
