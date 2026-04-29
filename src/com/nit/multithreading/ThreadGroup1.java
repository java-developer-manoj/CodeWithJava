package com.nit.multithreading;

class Uff implements Runnable {

	@Override
	public void run() {

		for (int i = 0; i <= 5; i++) {
			String name = Thread.currentThread().getName();
			System.out.println(i + " " + name);
			try {
				Thread.sleep(300);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

	}

}

public class ThreadGroup1 {

	public static void main(String[] args) {

		ThreadGroup tg = new ThreadGroup("Thread Group");

		Thread t1 = new Thread(tg, new Uff(), "child-1");
		Thread t2 = new Thread(tg, new Uff(), "child-2");
		Thread t3 = new Thread(tg, new Uff(), "child-3");
		t1.start();
		t2.start();
		t3.start();
		System.out.println(tg.getName());
		System.out.println(tg.activeCount());
	}

}
