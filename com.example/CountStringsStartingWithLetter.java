import java.util.Arrays;
import java.util.List;

public class CountStringsStartingWithLetter {

    public static void main(String[] args) {

        // List of strings
        List<String> list = Arrays.asList(
                "Apple", "Dragonfruit", "Lichi", "Mango", "Mooseberry", "Orange"
        );

        // Count strings starting with "M" using Stream API
        long count =
                list.stream()
                        .filter(s -> s.startsWith("M"))
                        .count();

        // Print result
        System.out.println("Original List: " + list);
        System.out.println("Number of strings starting with 'M': " + count);
    }
}