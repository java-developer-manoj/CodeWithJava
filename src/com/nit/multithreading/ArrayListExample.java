package com.nit.multithreading;

import java.util.ArrayList;
import java.util.Collections;

public class ArrayListExample {
    public static void main(String[] args) {

        ArrayList<Integer> arrayList=new ArrayList<>();
        arrayList.add(2);
        arrayList.add(3);
        arrayList.add(4);
        arrayList.add(5);
        Collections.reverse(arrayList);
        int k=2;

        Integer sum=0;
        for (int i=0;i<k;i++)
        {
        int happiness= arrayList.get(i)-i;
        sum+=Math.max(happiness,0);
        }
        System.out.println(sum);
    }
}
