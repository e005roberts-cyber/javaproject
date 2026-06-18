// Name: Emmanuel Adedotun Roberts
// Matric Number: EU240102-4243

import java.util.Scanner;

public class GreetingProgram {

    public static void main(String[] args) {

        // Scanner object
        Scanner input = new Scanner(System.in);

        // Read user's name
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        // Greeting
        System.out.println("Hello, " + name + "!");
        System.out.println("Welcome to Java Programming.");

        input.close();
    }
}