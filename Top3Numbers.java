import java.util.*;
import java.util.stream.*;

public class Top3Numbers {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 50, 30, 90, 70, 20);

        List<Integer> top3 = numbers.stream()
                .sorted(Comparator.reverseOrder()) // sort descending
                .limit(3) // take top 3
                .collect(Collectors.toList());

        System.out.println(top3);
    }
}