package Streams;

import java.util.*;
public class Uppercase {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(
            Arrays.asList(1,2,3,4)
        );

        // list.addAll(list);
        System.out.println(list);
        List<Integer> evenBool = list.stream().map(num->num%2==0?1:0).toList();
        System.out.println(evenBool);
        // list.replaceAll(str -> str.toUpperCase());

        // System.out.println(list);
        // list.replaceAll(str -> str.toLowercase());

    }
}
