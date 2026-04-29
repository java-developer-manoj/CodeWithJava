package com.nit.statica.nonstatic;

public class NonStaticBlockCheck {

    {
        System.out.println("1st non-static");
    }

    public NonStaticBlockCheck()
    {
        System.out.println("constructor");
    }

    {
        System.out.println("2nd non-static");
    }
    {
        System.out.println("3rd non-static");
    }



    public static void main(String[] args) {

        NonStaticBlockCheck ns=new NonStaticBlockCheck();
        NonStaticBlockCheck ns1=new NonStaticBlockCheck();
        NonStaticBlockCheck ns2=new NonStaticBlockCheck();
        NonStaticBlockCheck ns3=new NonStaticBlockCheck();

    }
}
