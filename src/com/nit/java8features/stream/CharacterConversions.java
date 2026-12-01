package com.nit.java8features.stream;

public class CharacterConversions {
    public static void main(String[] args) {

        String str = "StRiNg";
        StringBuilder sb = new StringBuilder();
        for (int i=0;i<str.length();i++){
             if(Character.isLowerCase(str.charAt(i)))
             {
                 final char c = str.charAt(i);
                 final char upperCase = Character.toUpperCase(c);
                 sb.append(upperCase);
             }
             else {
                 final char c = str.charAt(i);
                 final char lowerCase = Character.toLowerCase(c);
                 sb.append(lowerCase);
             }

        }
        System.out.println(sb);
    }
}
