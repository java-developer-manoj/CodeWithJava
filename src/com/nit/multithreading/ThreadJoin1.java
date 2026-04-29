package com.nit.multithreading;

class Alpha extends Thread {

	@Override
	public void run() {
		String name = Thread.currentThread().getName();

		Beta b = new Beta();
		b.setName("Beta");
		b.start();
		try {
			b.join();
			for (int i = 0; i <= 10; i++) {
				System.out.println(i + " " + name);
				Thread.sleep(750);
			}

		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}

class Beta extends Thread {

	@Override
	public void run() {
		String name = Thread.currentThread().getName();

		for (int i = 0; i <= 10; i++) {
			System.out.println(i + " " + name);
			try {
				Thread.sleep(750);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

public class ThreadJoin1 {

	public static void main(String[] args) {

		Alpha a = new Alpha();
		a.setName("alpha");
		a.start();

	}

}
