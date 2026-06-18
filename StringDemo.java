// Name: Emmanuel Adedotun Roberts
// Matric Number: EU240102-4243
public class StringDemo {

    public static void main(String[] args) {

        // One specific string
        String str = "Hello Java";

        // Basic String Methods
        System.out.println("Original String: " + str);
        System.out.println("Length: " + str.length());
        System.out.println("First char: " + str.charAt(0));
        System.out.println("Substring: " + str.substring(0, 5));
        System.out.println("Uppercase: " + str.toUpperCase());

        // Reverse String
        String reversed = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }

        System.out.println("Reversed String: " + reversed);

        // Vowel Counter
        int vowels = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = Character.toLowerCase(str.charAt(i));

            if (ch == 'a' || ch == 'e' || ch == 'i'
                    || ch == 'o' || ch == 'u') {
                vowels++;
            }
        }

        System.out.println("Number of vowels: " + vowels);

        // Palindrome Check
        String clean = str.replace(" ", "").toLowerCase();
        String reverseClean = "";

        for (int i = clean.length() - 1; i >= 0; i--) {
            reverseClean += clean.charAt(i);
        }

        if (clean.equals(reverseClean)) {
            System.out.println("Palindrome: Yes");
        } else {
            System.out.println("Palindrome: No");
        }

        // Character Analysis with ASCII Values
        System.out.println("\nCharacter Analysis:");

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            System.out.println(ch + " = " + (int) ch);
        }
    }
}