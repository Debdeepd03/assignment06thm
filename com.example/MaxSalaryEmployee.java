import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
class Employee {

    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public double getSalary() {
        return salary;
    }
    @Override
    public String toString() {
        return id + " " + name + " " + salary;
    }
}

public class MaxSalaryEmployee {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Debdeep", 50000),
                new Employee(2, "Rishin", 70000),
                new Employee(3, "Upayan", 60000),
                new Employee(4, "Amit", 90000)
        );

        // Find employee with maximum salary
        Employee maxSalary =
                employees.stream()
                        .max(Comparator.comparing(Employee::getSalary))
                        .orElse(null);

        System.out.println("Employee with Maximum Salary:");
        System.out.println(maxSalary);
    }
}