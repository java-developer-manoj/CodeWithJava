package com.nit.abstraction;

interface ObjectClassMethods{
	
     String toString();
	 int hashCode();
     boolean equals(Object obj);
	/*
	 * public final abstract Class getClass();
	 * 
	 * Error 
	 * -----
	 * can't create getClass method because it's final method
	 */	
}


public class InterfaceWithObjectClassMethods1 {

}
