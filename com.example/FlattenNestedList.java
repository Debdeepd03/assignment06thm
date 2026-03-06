import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class FlattenNestedList {

    public static void main(String[] args) {

        // Creating a nested list of integers
        List<List<Integer>> nestedList = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6, 7, 8),
                Arrays.asList(9)
        );

        // Flatten the nested list using Stream API
        List<Integer> flat =
                nestedList.stream()
                        .flatMap(Collection::stream)//.flatMap(list -> list.stream())
                        .toList();

        // Print results
        System.out.println("Nested List: " + nestedList);
        System.out.println("Flattened List: " + flat);
    }
}