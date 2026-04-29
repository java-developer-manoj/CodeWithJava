package com.nit.multithreading;
class Volatile{

    int value=0;
    public void reader() {
        System.out.println("Reader Reading Value "+value);
        while (value==0) {
           //keep checking
        }
        System.out.println("Read Recieve the value "+value);
    }

    public void writer() {
        System.out.println(" Reading Value "+value);
        while (value==0) {
            //keep checking
        }
        System.out.println("Read Recieve the value "+value);
    }


}
public class VolatileKeyWord {

    public static void main(String[] args) {


    }
}
