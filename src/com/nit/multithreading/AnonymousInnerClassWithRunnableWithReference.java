package com.nit.multithreading;

public class AnonymousInnerClassWithRunnableWithReference {

	public static void main(String[] args) {


		new Thread(()-> System.out.println("Run method of Runnable interface")).start();

		 Thread t=new Thread(() -> System.out.println("Run method of Runnable interface"),"1st thread");
		 t.start();
		System.out.println(t.getName());
		System.out.println(Thread.currentThread().getName());

	}

}
