package Streams;

import java.util.*;

public class MinMax{
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(23,34,57,34,67,18,56);
        // Optional<Integer> min  = list.stream().min((a,b)->a-b);
        Optional<Integer> min  = list.stream().max((a,b)->a-b);
        min.ifPresent(System.out::println);
    }
}    