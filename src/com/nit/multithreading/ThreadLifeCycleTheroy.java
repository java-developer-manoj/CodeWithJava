package com.nit.multithreading;

public class ThreadLifeCycleTheroy {

	/*
	 * As we know thread is well known for independent execution.
	 * but still it has life cycle during the execution.
	 * 1.Born state(New state)(whenever create thread)
	 * 2.Runnable state(ready to start)(whenever we call the start method)
	 * 3.Running state (run method is calling)
	 * 4.Waiting state(sleep,join,wait)
	 * 5.Exit/Dead state
	 * 
	 * 1.New State/Born state
	 * ----------------------
	 * whenever we create a thread instance a thread comes to new state/born state.
	 * New State doesn't means that Thread has started yet only the object/instance 
	 * of Thread class is created. 
	 * 
	 * 2.Runnable State
	 * ----------------
	 * whenever we call a start method on thread reference then the thread is move to runnable state.
	 * 
	 * 3.Running State
	 * ----------------
	 * If a thread is in running state that means the thread is executing its own run method.
	 * 
	 *  4.Waiting state
	 *  ---------------
	 *  If a thread is in waiting state that means the thread is wait for it's time period 
	 *  to complete.Once the waiting period is complete it re-enter to runnable state to 
	 *  complete remaining task. 
	 *  
	 *  Exit/Dead state
	 *  ---------------
	 *  Once the Thread is successfully completed its run method then the thread is move to dead state.
	 */
	public static void main(String[] args) {


	}

}
