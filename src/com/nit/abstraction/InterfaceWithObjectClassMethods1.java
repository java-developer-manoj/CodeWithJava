package com.nit.abstraction;

interface ObjectClassMethods{
	
	public abstract String toString();
	public abstract int hashCode();
	public abstract boolean equals(Object obj);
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
