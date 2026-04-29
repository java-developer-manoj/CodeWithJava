package com.nit.map;

import java.util.Hashtable;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Hashtable_NullEntry_Entry_EntrySet {

	public static void main(String[] args) {

		Hashtable<String, Integer> ht = new Hashtable<String, Integer>();
		ht.put("Hyderabad", 500016);
		ht.put("Mancherial", 500012);
		ht.put("Vizag", 500015);
		ht.put("Tamilnadu",500014);
		/*
		 * ht.put(null, 500461);//exception runtime 
		 * ht.put("Delhi", null);//exception runtime
		 * 
		 */
		
		System.out.println(ht);
		System.out.println("--------------------");
		for(Entry<String, Integer> m:ht.entrySet())
		{
			System.out.println("Key :"+m.getKey()+" Value :"+m.getValue());
		}
		
		
	}

}
