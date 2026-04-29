package com.nit.multithreading;

public class ThreadYield {

	public static void main(String[] args) {
		/*
		 * It is a static method thread class.
		 * 
		 * Whenever we call a yield method the current execution 
		 * thread will make a request to the thread scheduler to
		 * stop its execution and move to runnable  state and
		 * so other threads which are available in Runnable state with same priority 
		 * or high priority will entered into the running state.
		 * 
		 * The Thread scheduler can accept or deny this request
		 * 
		 *If the threads which are available in Runnable state with having low priority 
		 *then the current thread will continue the execution.
		 * 
		 * 
		 * 
		 */
	}

}
