// Name: Emmanuel Adedotun Roberts
// Matric Number: EU240102-4243

// Single-line comment example

/*
   Multi-line comment example
   This program prints Hello World,
   shows variables, and reads a name
   using Scanner.
*/

import java.util.Scanner;

public class HelloWorld {

    public static void main(String[] args) {

        // Integer variable
        int level = 200;

        // Double variable
        double cgpa = 4.50;

        // Boolean variable
        boolean isStudent = true;

        // Scanner object
        Scanner input = new Scanner(System.in);

        // Output statements
        System.out.println("Hello World!");
        System.out.println("My name is Emmanuel Adedotun Roberts");

        // Printing variables
        System.out.println("Level: " + level);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Student Status: " + isStudent);

        // Reading user's name
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        // Greeting message
        System.out.println("Hello, " + name + "!");
        System.out.println("Welcome to Java Programming.");

        input.close();
    }
}