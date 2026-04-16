package Streams;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamEx {
    public static void main(String[] args) {
        List data = Arrays.asList(23,45,12,56,78,90);
        // List data = 
        // List info = Stream.of(45,68,63,54,9,"info");
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(23);
        list.addAll(List.of(34,56,78));
        list.addAll(data);
        System.out.println(list);  
        Stream listStream = data.stream();
    }
}
