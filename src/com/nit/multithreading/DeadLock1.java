package com.nit.multithreading;
class A{

    public synchronized void m1(B b) throws InterruptedException {
        System.out.println("A class m1 method");
        Thread.sleep(50000);
        b.last();
    }

    public synchronized void last() {
        System.out.println("A class last method");
    }

}
class B{
    public synchronized void m1(A a) throws InterruptedException {
        System.out.println("B class m2 method");
        Thread.sleep(50000);
        a.last();
    }

    public synchronized void last()
    {
        System.out.println("B class last method");
    }
}
public class DeadLock1 extends Thread {
       A a=new A();
       B b=new B();

       public void test() throws InterruptedException {
           this.start();
           a.m1(b);
       }

       public void run()
       {
           try {
               b.m1(a);
           } catch (InterruptedException e) {
               throw new RuntimeException(e);
           }
       }

    public static void main(String[] args) throws InterruptedException {
        DeadLock1 deadLock1=new DeadLock1();
        deadLock1.test();

    }

}
