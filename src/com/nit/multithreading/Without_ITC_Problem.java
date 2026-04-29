package com.nit.multithreading;

class Test implements Runnable {

	int sum = 0;

	@Override
	public void run() {

		for (int i = 0; i <= 10; i++) {
			sum += i;
			try {
				Thread.sleep(200);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

	}

}

public class Without_ITC_Problem {

	public static void main(String[] args) {

		Test t = new Test();
		Thread t1 = new Thread(t, "child");
		t1.start();
		try {
			Thread.sleep(200);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println(t.sum);
	}

}
