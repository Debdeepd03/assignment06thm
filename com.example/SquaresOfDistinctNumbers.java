import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SquaresOfDistinctNumbers {

    public static void main(String[] args) {

        // Input list with duplicate numbers
        List<Integer> list = Arrays.asList(1, 2, 3, 2, 4, 3, 5);

        // Generate squares of distinct numbers using Stream API
        List<Integer> squares =
                list.stream()
                        .distinct()
                        .map(n -> n * n)
                        .collect(Collectors.toList());

        // Print results
        System.out.println("Original List: " + list);
        System.out.println("Squares of Distinct Numbers: " + squares);
    }
}