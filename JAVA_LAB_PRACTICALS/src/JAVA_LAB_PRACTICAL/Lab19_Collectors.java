
package JAVA_LAB_PRACTICAL;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employee {

    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String toString() {
        return name + " - " + department + " - " + salary;
    }
}

public class Lab19_Collectors {

    public static void main(String[] args) {

        // Creating employee records
        List<Employee> employees = Arrays.asList(
            new Employee(1, "Mansha", "IT", 50000),
            new Employee(2, "Ishika", "HR", 40000),
            new Employee(3, "Chetanya", "IT", 60000),
            new Employee(4, "Jivaj", "HR", 45000),
            new Employee(5, "Nitin", "Finance", 55000)
        );

        // 1. Display all employees
        System.out.println("All Employees:");
        employees.forEach(System.out::println);

        // 2. Count total employees
        long count = employees.stream()
                .collect(Collectors.counting());

        System.out.println("\nTotal Employees: " + count);

        // 3. Calculate average salary
        double averageSalary = employees.stream()
                .collect(Collectors.averagingDouble(e -> e.salary));

        System.out.println("Average Salary: " + averageSalary);

        // 4. Calculate total salary
        double totalSalary = employees.stream()
                .collect(Collectors.summingDouble(e -> e.salary));

        System.out.println("Total Salary: " + totalSalary);

        // 5. Find employee with highest salary
        Employee highest = employees.stream()
                .max((e1, e2) ->
                    Double.compare(e1.salary, e2.salary))
                .orElse(null);

        System.out.println("Highest Paid Employee: " + highest);

        // 6. Group employees by department
        Map<String, List<Employee>> groupedEmployees =
                employees.stream()
                .collect(Collectors.groupingBy(e -> e.department));

        System.out.println("\nEmployees Grouped By Department:");
        groupedEmployees.forEach((department, list) -> {
            System.out.println(department + ": " + list);
        });

        // 7. Partition employees based on salary
        Map<Boolean, List<Employee>> partitionedEmployees =
                employees.stream()
                .collect(Collectors.partitioningBy(e -> e.salary >= 50000));

        System.out.println("\nEmployees With Salary >= 50000:");
        System.out.println(partitionedEmployees.get(true));

        System.out.println("Employees With Salary < 50000:");
        System.out.println(partitionedEmployees.get(false));
    }
}
