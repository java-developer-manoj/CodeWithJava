package com.nit.multithreading;

class Resource {

	boolean flag = false;

	public synchronized void waitMethod() {
		while (!flag) {

			try {
				System.out.println(Thread.currentThread().getName()+" is waiting");
				wait();
				System.out.println("Notifiaction Reached!!");
			} catch (InterruptedException e) {
				e.printStackTrace();
			}

		}

	}

	public synchronized void notifyMethod() {

		System.out.println("NotifyAll");
		flag = true;
		notifyAll();

	}

}

public class InterThreadNotifyAll {

	public static void main(String[] args) {

		Resource r = new Resource();

		Thread t1 = new Thread(r::waitMethod, "child-1");
		Thread t2 = new Thread(r::waitMethod, "child-2");
		Thread t3 = new Thread(r::waitMethod, "child-3");
		t1.start();
		t2.start();
		t3.start();

		try {
			Thread.sleep(200);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		Thread t4 = new Thread(r::notifyMethod, "child-4");
		t4.start();

	}

}
