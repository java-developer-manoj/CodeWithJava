package com.nit.DSA.LeetCode.Strings;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class SplitBySeparator {

        public static void main(String[] args) {

            final List<String> result = splitWordsBySeparator(List.of("#a$f$nwgq#vw"), '$');
            System.out.println(result);
        }

        public static List<String> splitWordsBySeparator(List<String> words, char separator) {

            List<String> result = new ArrayList<>();

            for (String word : words) {
                String[] split = word.split(Pattern.quote(String.valueOf(separator)));

                for (String s : split) {
                    if (!s.isEmpty()) {
                        result.add(s);
                    }
                }
            }

            return result;
        }

}
