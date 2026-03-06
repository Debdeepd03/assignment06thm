//Printing Second Highest Number in a List using Stream API.
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class SecondHighestNumber {

     static void main(String[] args) {

        //  List of integers creation
        List<Integer> list = Arrays.asList(40, 40, 40, 40, 40, 40, 40);

        // Finding the second highest number using Stream API
        int secondHighest = list.stream()
                .sorted(Comparator.reverseOrder())
                .distinct()
                .skip(1)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No second highest number found"));

        // Printing result
        IO.println("List: " + list);
        IO.println("Second Highest Number: " + secondHighest);
    }
}