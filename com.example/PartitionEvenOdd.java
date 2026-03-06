import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitionEvenOdd {

    public static void main(String[] args) {

        // List of odd and even numbers
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9,10,12,14);

        // Partition numbers into even and odd using Stream API
        Map<Boolean, List<Integer>> partition =
                list.stream()
                        .collect(Collectors.partitioningBy(n -> n % 2 == 0));

        // Printing results 
        System.out.println("Original List: " + list);
        System.out.println("Even Numbers: " + partition.get(true));
        System.out.println("Odd Numbers: " + partition.get(false));
    }
}