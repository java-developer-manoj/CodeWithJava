package com.nit.java8features.stream;

public class CharacterConversions {
    public static void main(String[] args) {

        String str = "StRiNg";
        StringBuilder result = new StringBuilder();

        for (int i=0;i<str.length();i++)
        {
            final char c = str.charAt(i);
            if(Character.isLowerCase(c)){
                result.append(String.valueOf(c).toUpperCase());
            }
            else {
                result.append(String.valueOf(c).toLowerCase());
            }
        }
        System.out.println(result);
    }
}
