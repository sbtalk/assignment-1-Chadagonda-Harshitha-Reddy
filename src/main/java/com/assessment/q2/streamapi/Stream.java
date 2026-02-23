package com.assessment.q2.streamapi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Stream {
    static void main() {
        List<Integer> num= Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15);
        System.out.println("Even Numbers");
        num.stream().filter(n->n%2==0).forEach(System.out::println);
        Optional<Integer> sum=num.stream().reduce((a, b)->(a+b));
        System.out.println("\nSum of numbers: "+sum.get());
        System.out.println("\nDescending order");
        num.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
    }
}
