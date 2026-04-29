package com.nit.collection.list;

public class VectorTheory {

	public static void main(String[] args) {

		/*
		 * Vector 
		 * ------ 
		 * public class Vector extends AbstractList implements List<E>,Serialzable,Cloneable,RandomAccess
		 * 
		 * Vector is a predefined class available in java.util package under list
		 * interface.
		 * 
		 * Vector is always from java means it is available from jdk 1.0 version.
		 *
		 * vector and HashTable these two classes are available from jdk 1.0,remaining
		 * collection classes we added from java 1.2 version.That is the reason vector
		 * and HashTable called Legacy classes
		 * 
		 * The main difference between vector and ArrayList ,ArrayList methods are not
		 * synchronized multiple threads can entered into these methods on the other
		 * hand most of the vector methods are synchronized so only one thread can
		 * entered into these methods so vector is slow compare to array list while
		 * retrieving the data.
		 * 
		 * We should go with Arraylist when thread safety is not required,we should go
		 * with vector when thread safety is required.
		 * 
		 * It also stores the elements on the basis of index. it is dynamical growable
		 * array.the initial capacity of vector is 10.the next capacity double of
		 * current capacity.
		 */

	}

}
