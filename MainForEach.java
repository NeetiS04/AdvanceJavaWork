package all;
import java.util.*;

public class MainForEach {
    public static void main(String[] args) {
        int data[] = new int[] {12,34,5,24,65};
        List<Integer> listData = Arrays.stream(data).boxed().toList();
        listData.forEach(System.out::println);
        // System.out.println(listData);
    }
}
