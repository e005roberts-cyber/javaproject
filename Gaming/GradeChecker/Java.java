package GradeChecker;


    import java.util.Scanner;

public class Java {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter grade here: ");
        int grade = input.nextInt();

        if (grade >= 69) {
            System.out.println("Grade A");
        } else if (grade >= 59) {
            System.out.println("Grade B");
        } else if (grade >= 49) {
            System.out.println("Grade C");
        }

        input.close();
    }
}
