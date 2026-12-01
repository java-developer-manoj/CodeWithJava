package com.smart_intelectual;

public class StringPalindrome {
    public static void main(String[] args) {
        
        String str="RacecaR";
        boolean isPalindrome=true;

        for (int i = 0; i <str.length()/2 ; i++) {
            if(str.charAt(i)!=str.charAt(str.length()-i-1)){
                isPalindrome=false;
            }

        }
        System.out.println(isPalindrome);
        
    }
}
