package com.nit.java8features.Date;

import java.util.*;
import java.util.stream.Collectors;

public class StringDateFormat {
    public static String preprocessDate(String date) {

        Map<String, String> monthMap = new HashMap<>();
        monthMap.put("Jan", "01");
        monthMap.put("Feb", "02");
        monthMap.put("Mar", "03");
        monthMap.put("Apr", "04");
        monthMap.put("May", "05");
        monthMap.put("Jun", "06");
        monthMap.put("Jul", "07");
        monthMap.put("Aug", "08");
        monthMap.put("Sep", "09");
        monthMap.put("Oct", "10");
        monthMap.put("Nov", "11");
        monthMap.put("Dec", "12");

        String[] parts = date.split(" ");

        // Extract numeric day
        String day = parts[0].replaceAll("[^0-9]", "");
        String month = monthMap.get(parts[1]);
        String year = parts[2];

        return day + "-" + month + "-" + year;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


            String date = sc.nextLine().trim();
            System.out.println(preprocessDate(date));


        sc.close();


    }
}
