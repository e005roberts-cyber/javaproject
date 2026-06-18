import java.util.Scanner;

public class MathDemo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Original Variables
        int a = 10, b = 3;
        double c = 5.5;

        System.out.println("Sum: " + (a + b));
        System.out.println("Modulus: " + (a % b));
        System.out.println("Square root: " + Math.sqrt(c));
        System.out.println("Random: " + Math.random());

        // ===============================
        // Simple Calculator
        // ===============================

        System.out.print("\nEnter first number: ");
        double num1 = input.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = input.nextDouble();

        System.out.println("Addition: " + (num1 + num2));
        System.out.println("Subtraction: " + (num1 - num2));
        System.out.println("Multiplication: " + (num1 * num2));
        System.out.println("Division: " + (num1 / num2));

        // ===============================
        // Random Number (1 - 100)
        // ===============================

        int randomNumber = (int)(Math.random() * 100) + 1;

        System.out.println("\nRandom Number (1-100): " + randomNumber);

        // ===============================
        // Area of a Circle
        // ===============================

        System.out.print("\nEnter radius of circle: ");
        double radius = input.nextDouble();

        double area = Math.PI * radius * radius;

        System.out.println("Area of Circle: " + area);

        // ===============================
        // Integer Overflow Example
        // ===============================

        int big1 = 2000000000;
        int big2 = 2000000000;

        int overflowResult = big1 + big2;

        System.out.println("\nInteger Overflow Result: " + overflowResult);

        // Fixing Overflow using long
        long fixedResult = (long) big1 + big2;

        System.out.println("Correct Result using long: " + fixedResult);

        input.close();
    }
}