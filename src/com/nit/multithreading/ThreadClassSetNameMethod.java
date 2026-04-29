package com.nit.multithreading;

class Show extends Thread {
	@Override
	public void run() {
		System.out.println("Child thread name is:" + Thread.currentThread().getName());
	}
}

public class ThreadClassSetNameMethod {

	public static void main(String[] args) {

		Show s1 = new Show();
		Show s2 = new Show();
		s1.setName("child-1");
		s2.setName("child-2");
		s1.start();
		s2.start();
		System.out.println("Main thread Name :" + Thread.currentThread().getName());
	}

}
