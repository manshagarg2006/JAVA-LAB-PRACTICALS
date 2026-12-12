
package JAVA_LAB_PRACTICAL;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Lab18_StreamAPI {

    public static void main(String[] args) {

        // Creating a list of numbers
        List<Integer> numbers = Arrays.asList(
                10, 25, 30, 45, 50, 60, 75, 80
        );

        System.out.println("Original List: " + numbers);

        // 1. Filter: Find even numbers
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        System.out.println("Even Numbers: " + evenNumbers);

        // 2. Map: Square each number
        List<Integer> squares = numbers.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());

        System.out.println("Squares: " + squares);

        // 3. Sorted: Sort numbers in ascending order
        List<Integer> sortedNumbers = numbers.stream()
                .sorted()
                .collect(Collectors.toList());

        System.out.println("Sorted Numbers: " + sortedNumbers);

        // 4. Filter numbers greater than 40
        List<Integer> greaterThan40 = numbers.stream()
                .filter(n -> n > 40)
                .collect(Collectors.toList());

        System.out.println("Numbers Greater Than 40: "
                + greaterThan40);

        // 5. ForEach: Display each number
        System.out.println("Displaying Numbers:");

        numbers.stream()
                .forEach(n -> System.out.print(n + " "));
    }
}
