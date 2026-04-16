import java.util.Arrays;
import java.util.List;

public class Reduce {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);

        int sum = numbers.stream()
                .filter(n -> n % 2 == 0)   // keep even numbers
                .reduce(0, (a, b) -> a + b); // sum them

        System.out.println("Sum of even numbers: " + sum);
    }
}