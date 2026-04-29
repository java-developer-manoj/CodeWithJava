package com.nit.collection.set;

import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSet_Subset_Headset_Tailset {

	public static void main(String[] args) {

		TreeSet<Integer> s = new TreeSet<Integer>();
		s.add(1322);
		s.add(1432);
		s.add(1491);
		s.add(1110);
		s.add(1098);
		s.add(1678);
		s.add(1600);
		s.add(1500);
		s.add(1800);
		s.add(2000);

//		TreeSet<Object> ts=new TreeSet<>();
//		ts.add("aa");
//		ts.add(1);
//		ts.add('a');
//		System.out.println(ts);Exception.....

		SortedSet<Integer> subSet = s.subSet(1500, 2000);
		// >=1500&&< 2000
		System.out.println(subSet);

		SortedSet<Integer> headSet = s.headSet(1500);
		System.out.println(headSet);// <1500

		SortedSet<Integer> tailSet = s.tailSet(1600);

		System.out.println(tailSet);//greater than and equal

		System.out.println(s.first());// lowest value
		System.out.println(s.last());// highest value
	}

}
