package com.nit.abstraction;


record Shoaib(int id,String name){

}

class Outer {
   static int x = 10;
    class Inner {
      static  int x = 20;
        void show() {
            System.out.println(x);
            System.out.println(x);
        }
    }
}


 class Testt {

    int x = 100;

     class Hii {
int x=2000;
        void m1() {
          int x = 200;
            System.out.println(x);
           System.out.println(this.x);
        }
    }
}


public class Test_New {


    public static void main(String[] args) {

        final Testt.Hii hii =  new Testt().new Hii();
        hii.m1();

    }

}
