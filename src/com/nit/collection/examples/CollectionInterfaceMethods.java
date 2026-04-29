
package com.nit.collection.examples;

import java.util.Collection;
import java.util.Vector;

/*Collection is a framework which is introduced from java 1.2v
 * before collection framework in order work with single object 
 * we use vector and working with multiple objects we use Hash table
 * it is the sub class of Dictionary class these classes are called legacy
 * classes.
 * 
 * Legacy class Means the classes which are available from java 1.0 
 * those classes are called legacy classes.
 * 
 * 
 */
public class CollectionInterfaceMethods {

	public static void main(String[] args) {

		Collection<Integer> c = new Vector<>();
		c.add(11);
		c.add(32);
		c.add(26);
		c.forEach(System.out::println);
		/*
		 * add ----------- add method is used to add the elements in the collection.
		 */
		Collection<Integer> c1 = new Vector<>();
		c1.add(29);
		c1.add(34);
		c1.add(2);
		c1.add(87);
		 c.addAll(c1);
		System.out.println("------------");
		c.forEach(num -> System.out.println(num));
//		/*
//		 * add All ---------- it is used to insert the elements of specified collection
//		 * into existing collection
//		 */
//
//
		 c1.remove(2);
		System.out.println(c1);
		System.out.println(c);
		c.removeAll(c1);
		System.out.println(c);

		c1.removeAll(c);
		System.out.println(c1);
//		/*
//		 * remove -------- It is used to remove element from collection
//		 */
//
		  System.out.println(c1);
//
//		/*
	  c.removeAll(c);
		System.out.println(c);
//		 *
//		 * removeAll
//		 *  ---------
//		 *  if it's c.removeAll(c)===>it delete all the elements from c
//		 * if it's c1.removeAll(c1)===>it delete all the elements from c1
//		 *  if it's c.removeAll(c1)===>it delete all the c1 elements from c  It is used to remove all
//		 * the elements from the collection
//		 *
//		 *
//		 * System.out.println("c" + c);
//		 *
 c1.clear();
		System.out.println(c1);
//		 *
//		 * clear
//		 * -----
//		 * it is used delete the elements from collection.
//		 *
//		 *
//		 * System.out.println(c1);
//		 *
		  Collection<Integer> c3 = new Vector<Integer>();
		  c3.add(10);
		  c3.add(20);
		  c3.add(30);
		  c3.add(50);
		  Collection<Integer> c4 = new Vector<Integer>();
		  c4.add(10);
		  c4.add(20);
		  c4.add(30);
		  c4.add(500);
		  c3.retainAll(c4);

		System.out.println(c3);

//		 * retainAll
//		 * ----------
//		 * it is used to retain all the elements from the both the
//		 * collections
//		 *
//		 *
//		 * System.out.println(c3);
//		 *
//		 * boolean contains = c3.contains(30); System.out.println(contains);
//		 *
//		 * contains
//		 * ---------
//		 * if it's return true the element existing in that
//		 * collection
//		 *
//		 */
		
	}

}
