import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FirstNonRepeatedCharacter {

    public static void main(String[] args) {

        String str = "oranges";

        Character firstNonRepeat =
                str.chars()
                        .mapToObj(c -> (char) c)//this is to convert int stream to character stream
                        .collect(Collectors.groupingBy(
                                c -> c,
                                LinkedHashMap::new,
                                Collectors.counting()//this is to count the frequency of each character
                        ))
                        .entrySet()//this gives us a stream of Map.Entry<Character, Long>
                        .stream()
                        .filter(e -> e.getValue() == 1)
                        .map(Map.Entry::getKey)//this is to get the character from the entry
                        .findFirst()
                        .orElse(null);//this is to return null if there is no non-repeated character

        System.out.println("Input String: " + str);
        System.out.println("First Non-Repeated Character: " + firstNonRepeat);
    }
}