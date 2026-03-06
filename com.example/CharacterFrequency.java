// This code demonstrates how to calculate the frequency of each character in a given string using Java Streams.
import java.util.Map;
import java.util.stream.Collectors;
class CharacterFrequency {

    static void main(String[] args) {

        String str = "TEAMWORK";

        // Finding frequency of each character
        Map<Character, Long> freq =
                str.chars()
                   .mapToObj(c -> (char) c)
                   .collect(Collectors.groupingBy(
                           c -> c,
                           Collectors.counting()
                   ));

        // Printing the result
        IO.println("Input String: " + str);
        IO.println("Character Frequencies:");

        freq.forEach((character, count) ->
                IO.println(character + " : " + count));
    }
}