// This code demonstrates how to group a list of strings by their length using Java Streams.
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

 class GroupStringsByLength {

     static void main(String[] args) {

        // List of strings
        List<String> list = Arrays.asList(
                "Rishin", "Debdeep", "Upayan", "Rohit", "Amitava"
        );

        // Grouping strings by their length
        Map<Integer, List<String>> grouped =
                list.stream()
                        .collect(Collectors.groupingBy(String::length));

        // Printing the grouped result
        IO.println("Grouped Strings by Length:");
        grouped.forEach((length, words) ->
                IO.println(length + " -> " + words));
    }
}