package com.nit.multithreading;

public class AnonymousInnerClassWithThreadWithoutReference {

	public static void main(String[] args) {

		new Thread("child") {

			@Override
			public void run() {
				System.out.println("Thread: " + Thread.currentThread().getName());
			}

		}.start();

	}

}
