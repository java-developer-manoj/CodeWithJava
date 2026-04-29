package com.nit.multithreading;

class Animal{

    public synchronized void  eat(Human h) throws InterruptedException {
        System.out.println("Animal Eating by "+Thread.currentThread().getName());
        Thread.sleep(10000);
        h.walking();
    }

    public synchronized void running() throws InterruptedException {
        System.out.println("Animal Running by "+Thread.currentThread().getName());
    }
}
class Human{

    public synchronized void  barking(Animal a) throws InterruptedException {
        System.out.println("Animal barking by "+Thread.currentThread().getName());
        Thread.sleep(10000);
       a.running();
    }

    public synchronized void walking() throws InterruptedException {
        System.out.println("Animal walking by "+Thread.currentThread().getName());
    }

}
public class DeadLockNew extends Thread {
    Animal a=new Animal();
Human h=new Human();

    public void test() throws InterruptedException {
        this.start();
        a.eat(h);
    }
    @Override
    public void run()
    {
        try {
            h.barking(a);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
    public static void main(String[] args) throws InterruptedException {
        DeadLockNew testNew=new DeadLockNew();
       testNew.test();

    }
}
