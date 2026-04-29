package com.nit.multithreading;

class Loop extends Thread {
    int sum;

    @Override
    public void run() {
        synchronized (this) {
            System.out.println("child method execution start");
            for (int i = 0; i <= 10; i++) {
                sum += i;
            }
            System.out.println("child method execution end");
            System.out.println("sending notification");
            notify();
        }
    }
}


public class InterThreadCommunication {

    public static void main(String[] args) throws InterruptedException {

        Loop l=new Loop();
        l.start();

        synchronized (l) {
            System.out.println("Main thread started.");
            System.out.println("main thread is waiting");
            l.wait();
            System.out.println("notification recieved");
            System.out.println(l.sum);
        }

    }

}
