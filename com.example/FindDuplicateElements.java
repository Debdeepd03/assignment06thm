import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

class FindDuplicateElements {

     static void main(String[] args) {

        // Creating a list with duplicate elements
        List<Integer> list = Arrays.asList(10, 20, 30, 40, 20, 50, 30, 60, 10);

        // Finding duplicate elements using Stream API
        Set<Integer> duplicates =
                list.stream()
                        .filter(n -> Collections.frequency(list, n) > 1)
                        .collect(Collectors.toSet());

        // Printing results
        IO.println("Original List: " + list);
        IO.println("Duplicate Elements: " + duplicates);
    }
}