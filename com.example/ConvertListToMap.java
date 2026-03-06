import java.util.*;
import java.util.stream.Collectors;

class Employee {

    private int id;
    private String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

public class ConvertListToMap {

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee(1, "Rishin"),
                new Employee(2, "Tamoghna"),
                new Employee(3, "Upayan"),
                new Employee(4, "Debdeep")
        );

        // Convert List<Employee> to Map<ID, Name>
        Map<Integer, String> map =
                employees.stream()
                        .collect(Collectors.toMap(
                                Employee::getId,
                                Employee::getName
                        ));// This will create a Map where the key is the employee's ID and the value is the employee's name

        // Print the map
        System.out.println("Employee Map: " + map);
    }
}