package Streams;

import java.util.*;
import java.util.stream.Collectors;
public class Squares {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1,2,3));
        List<Integer> sqaured = list.stream().map(n->n*n).collect(Collectors.toList());
        System.out.println(sqaured);
    }
}
