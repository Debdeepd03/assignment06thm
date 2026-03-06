import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class CheckUniqueElements {

    public static void main(String[] args) {

        // Example list
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6);
        // Check if all elements are unique
        boolean allUnique =
                list.stream()
                        .allMatch(new HashSet<>()::add);//this creates a new HashSet and tries to add each element of the stream to it. If an element is already in the set, add() will return false, causing allMatch() to return false as well.

        // Print result
        System.out.println("List: " + list);
        System.out.println("All elements unique? " + allUnique);
    }
}