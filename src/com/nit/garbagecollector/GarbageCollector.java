package com.nit.garbagecollector;
/*
 * It provides automatic memory management
 * 
 * it is a demon thread which is running in 
 * the background of the program to manage the memory. 
 * 
 * As we know all the objects are stored in the heap area.
 * 
 * Gc will scan the heap area to identify the objects 
 * which objects doesn't contain reference and make 
 * those objects eligible for gc
 * 
 * It uses an algorithm mark and sweep to delete the 
 * unused objects from the memory
 * 
 * Three ways to make an object eligible for gc
 * 
 * 1.Employee emp=new Employee();
 * Employee emp=null;
 * 
 * 2.Employee emp1=new Employee();
 *    emp1=new Employee();(Assigning new object to the existing reference)
 *    
 * 3.object creation in inside the method   
 *    
 * 
 */
public class GarbageCollector {
	int x=100;
	public static void main(String[] args) {
		
		/*Heap Memory 
		 * 1000x Object x=100
		 * 2000x Object x=100
		 */
		
		/*
		 * Stack Memory
		 * 
		 * y:200
		 * 
		 * gc:1000x then  2000x
		 * 
		 * 
		 */
		int y=200;
		GarbageCollector gc=new GarbageCollector();
		                 gc=new GarbageCollector();
		                 
		
		
		
	}

}
