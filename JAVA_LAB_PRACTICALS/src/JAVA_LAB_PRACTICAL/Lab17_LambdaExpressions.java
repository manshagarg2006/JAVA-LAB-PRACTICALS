
package JAVA_LAB_PRACTICAL;

// Functional Interface
@FunctionalInterface
interface Calculator {

    int calculate(int a, int b);

}

public class Lab17_LambdaExpressions {

    public static void main(String[] args) {

        // Addition using Lambda Expression
        Calculator addition = (a, b) -> a + b;

        // Subtraction using Lambda Expression
        Calculator subtraction = (a, b) -> a - b;

        // Multiplication using Lambda Expression
        Calculator multiplication = (a, b) -> a * b;

        // Division using Lambda Expression
        Calculator division = (a, b) -> a / b;

        int num1 = 20;
        int num2 = 10;

        System.out.println("First Number: " + num1);
        System.out.println("Second Number: " + num2);

        System.out.println("Addition: "
                + addition.calculate(num1, num2));

        System.out.println("Subtraction: "
                + subtraction.calculate(num1, num2));

        System.out.println("Multiplication: "
                + multiplication.calculate(num1, num2));

        System.out.println("Division: "
                + division.calculate(num1, num2));
    }
}
