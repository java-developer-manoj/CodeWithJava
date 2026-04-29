package com.nit.wildcardentry;

import java.util.ArrayList;
import java.util.List;




public class WildCardEntryExamples {
    public static void main(String[] args) {



        List<? extends Number> list = List.of(1, 2, 3);

         Number n = list.get(0);
        System.out.println(n);

//    list.add(10);  giving error  ,,we can only read we can't add if we use extends


        List<? super Number> list1= new ArrayList<>();
        list1.add(11);
        list1.add(12);
        list1.add(15);
        Number num = list.get(0);
          list1.add(10); //it is possible.. beacuse of super
        System.out.println(num);

        


    }
}
