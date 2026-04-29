package com.nit.multithreading;

class Yield extends Thread {
	@Override
	public void run() {

		for (int i = 0; i <= 10; i++) {
			String name = Thread.currentThread().getName();
			System.out.println(i + " " + name);
//			if (name.equals("child-1")) {
//				Thread.yield();
//			}
		}

	}

}

public class ThreadYieldMethod {

	public static void main(String[] args) throws InterruptedException {

		Yield y1 = new Yield();
		Yield y2 = new Yield();
		y1.setName("child-1");
		y2.setName("child-2");
		y1.start();
		y1.join();
		y2.start();

	}

}
