import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JoinStrings {

    public static void main(String[] args) {

        // List of strings
        List<String> list = Arrays.asList("Java", "Python", "Spring", "AI");

        // Join strings with a delimiter
        String joined =
                list.stream()
                        .collect(Collectors.joining(", "));// Join with delimiter, prefix, and suffix
        //joining method can also take prefix and suffix as arguments, for example:
        //String joined = list.stream().collect(Collectors.joining(", ", "[", "]"));
        // Print result
        System.out.println("Original List: " + list);
        System.out.println("Joined String: " + joined);
    }
}