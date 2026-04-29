package com.nit.multithreading;

public class ThreadPriorityTheory {

	public static void main(String[] args) {
		/*
		 * 
		 * In java, it is possible to assign priority of the thread in numbers from 1 to
		 * 10 only.
		 * 
		 * Here 1 is the minimum priority and 10 is the maximum priority.
		 * 
		 * Thread class provide the following methods to set and get the priority.
		 * 
		 * public void setPriority(int priority)to set the new priority of the thread
		 * 
		 * public int getPriority() to get the priority of the thread
		 * 
		 * In java whenever we create a thread then by default thread priority is 5
		 * because main thread default priority is 5
		 *
		 * Every Child thread create as a part of main thread will acquire the same
		 * priority of main thread.
		 *
		 * Thread class has provided the following predefined static and final variables
		 * to represents the priority
		 *
		 * Thread.MIN_PRIORITY;1
		 *
		 * Thread.NORM_PRIORITY;5
		 *
		 * Thread.MAX_PRIORITY;10
		 *
		 *
		 *  we can't set the thread priority beyond the limit(1-10),if we try to set
		 * the priority beyond the limit we will get an exception called IllegalArgument
		 * exception
		 *
		 * The thread which is having high priority it will complete it's task fast but
		 * there is no guarantee.
		 */

	}

}
