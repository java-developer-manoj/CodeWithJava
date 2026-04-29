package com.nit.string;

public class StringBuffer_Example {
    public static void main(String[] args) {
        StringBuffer sbf=new StringBuffer();

        System.out.println(sbf.capacity());//default capacity of stringbuffer is 16

        StringBuffer sbf1=new StringBuffer("Hello");
        System.out.println(sbf1.capacity());//21 is the capacity everytime it will same capacity the length

        sbf1.deleteCharAt(2);//it will remove that index character from the string
        System.out.println(sbf1);


//        String s=sbf1;//we can't assign stringbuffer directly to the string

        String s=sbf1.toString();//we have to use toString method to convert


    }


}
