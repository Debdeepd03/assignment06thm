import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MergeListsRemoveDuplicates {

    public static void main(String[] args) {

        // First list of integers
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);

        // Second list of integers
        List<Integer> list2 = Arrays.asList(4, 5, 6, 7, 8);

        // Merge lists and remove duplicates using Stream API
        List<Integer> merged =
                Stream.concat(list1.stream(), list2.stream())//concatenate the two streams from list1 and list2
                        .distinct()//. This will remove duplicate elements from the merged stream
                        .collect(Collectors.toList());

        // Print results
        System.out.println("List1: " + list1);
        System.out.println("List2: " + list2);
        System.out.println("Merged List (No Duplicates): " + merged);
    }
}