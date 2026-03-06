import java.util.*;
import java.util.stream.Collectors;

public class Top3FrequentElements {

    public static void main(String[] args) {

        // Input list with duplicate elements
        List<Integer> list = Arrays.asList(1,2,3,2,4,5,2,3,3,3,4,4,4,4,6,7,8);

        // Find top 3 most frequent elements using Stream API
        List<Integer> top3 =
                list.stream()//. This gives us a stream of integers from the list
                        .collect(Collectors.groupingBy(
                                n -> n,
                                Collectors.counting()
                        ))
                        .entrySet()//this gives us a stream of Map.Entry<Integer, Long>
                        .stream()//this is needed to sort the entries by their count
                        .sorted(Map.Entry.<Integer, Long>comparingByValue().reversed())//.sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))//.sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))
                        .limit(3)
                        .map(Map.Entry::getKey)
                        .collect(Collectors.toList());

        // Print result
        System.out.println("Original List: " + list);
        System.out.println("Top 3 Most Frequent Elements: " + top3);
    }
}