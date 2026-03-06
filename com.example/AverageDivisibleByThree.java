import java.util.Arrays;
import java.util.List;

class AverageDivisibleByThree {

     static void main(String[] args) {

        // List of integers
        List<Integer> list = Arrays.asList(3, 6, 9, 10, 12, 15, 20, 21);

        // Filter numbers divisible by 3 and calculate average
        double avg = list.stream()
                .filter(n -> n % 3 == 0)
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0);

        // Print result
        IO.println("Original List: " + list);
        IO.println("Average of numbers divisible by 3: " + avg);
    }
}