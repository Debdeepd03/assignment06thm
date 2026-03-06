import java.util.Arrays;
import java.util.List;

public class SkipFirstFiveElements {

    public static void main(String[] args) {

        // List of integers
        List<Integer> list = Arrays.asList(10, 20, 30, 40, 50, 60, 70, 80, 90);

        // Skip first 5 elements and print the rest using Stream API
        list.stream()
                .skip(5)//. This will skip the first 5 elements of the stream and return a new stream that starts from the 6th element
                .forEach(System.out::println);
    }
}