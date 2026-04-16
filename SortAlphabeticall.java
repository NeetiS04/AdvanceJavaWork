package Streams;

import java.util.*;
import java.util.stream.*;

public class SortAlphabeticall {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Zara", "Aman", "Aarav","Ravi", "Neha");

        List<String> sortedList = names.stream()
                .sorted() // natural (A → Z)
                .collect(Collectors.toList());

        System.out.println(sortedList);
    }
}

