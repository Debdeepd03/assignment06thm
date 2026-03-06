import java.util.Arrays;
import java.util.List;

class Employee {

    private int id;
    private String name;
    private int age;

    public Employee(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}

public class OldestEmployeeAge {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Kusal", 28),
                new Employee(2, "Rishin", 35),
                new Employee(3, "Upayan", 42),
                new Employee(4, "Rohit", 31)
        );

        // Find age of oldest employee
        int maxAge =
                employees.stream()
                        .mapToInt(Employee::getAge)//.mapToInt(employee -> employee.getAge())
                        .max()
                        .orElse(0);

        System.out.println("Age of Oldest Employee is: " + maxAge);
    }
}