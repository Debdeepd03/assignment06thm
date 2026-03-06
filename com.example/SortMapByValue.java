import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class SortMapByValue {

    static void main(String[] args) {

        // Creating a HashMap with some key-value pairs
        Map<String, Integer> map = new HashMap<>();

        map.put("Java", 10);
        map.put("Python", 8);
        map.put("C++", 5);
        map.put("Spring", 2);
        map.put("AI", 6);

        // Sorting map by value and collecting into a LinkedHashMap to maintain order
        Map<String, Integer> sorted =
                map.entrySet()
                        .stream()
                        .sorted(Map.Entry.comparingByValue())
                        .collect(Collectors.toMap(
                                Map.Entry::getKey,
                                Map.Entry::getValue,
                                (e1, e2) -> e1,
                                LinkedHashMap::new
                        ));

        // Printing results
        System.out.println("Original Map: " + map);
        System.out.println("Sorted Map by Values: " + sorted);
    }
}