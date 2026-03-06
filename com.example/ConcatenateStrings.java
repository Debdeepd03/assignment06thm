import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class ConcatenateStrings {

     static void main(String[] args) {

        // List of strings
        List<String> list = Arrays.asList("Java", "Python", "Spring", "AI");

        // Concatenate with delimiter, prefix, and suffix
        String result = list.stream()
                .collect(Collectors.joining(", ", "[", "]"));

        // Print result
        IO.println("Original List: " + list);
        IO.println("Concatenated String: " + result);
    }
}