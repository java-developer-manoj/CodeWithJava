
package com.smart_intelectual;

import java.util.*;
import java.util.stream.*;

public class PartitionStringsByLength {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("one", "three", "four", "hi");

        final Map<Boolean, List<String>> collect = list.stream().collect(Collectors.partitioningBy(s -> s.length() > 3));
        System.out.println(collect);
    }
}
