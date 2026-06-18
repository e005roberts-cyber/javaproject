//Name: Emmanuel Roberts
//Matric Number: EU240102-4243
//Assignment: Class and Object Statements Exercises

public class Student {

    String name;
    int age;

    public void introduce() {
        System.out.println("I am " + name + ", " + age + " years old");
    }

    public static void main(String[] args) {

        // Original Student Object
        Student student = new Student();
        student.name = "Alice";
        student.age = 20;
        student.introduce();

        // ==========================================
        // Exercise 1: Rectangle Class
        // ==========================================
        Rectangle rect = new Rectangle(10, 5);

        System.out.println("\nRectangle Details");
        System.out.println("Area: " + rect.calculateArea());
        System.out.println("Perimeter: " + rect.calculatePerimeter());

        // ==========================================
        // Exercise 2: Counter Class
        // ==========================================
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();

        System.out.println("\nNumber of Counter Objects Created: "
                + Counter.getCount());

        // ==========================================
        // Exercise 3: Book Class
        // ==========================================
        Book book = new Book(
                "Introduction to Java",
                "John Smith"
        );

        System.out.println("\nBook Details");
        book.displayDetails();

        // ==========================================
        // Exercise 4: Student Manager
        // ==========================================
        StudentRecord[] students = {
            new StudentRecord("Emmanuel", 19),
            new StudentRecord("Alice", 20),
            new StudentRecord("David", 21)
        };

        System.out.println("\nStudent Records");

        for (StudentRecord s : students) {
            s.displayStudent();
        }
    }
}

// ==========================================
// Exercise 1: Rectangle Class
// ==========================================
class Rectangle {

    double width;
    double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double calculateArea() {
        return width * height;
    }

    public double calculatePerimeter() {
        return 2 * (width + height);
    }
}

// ==========================================
// Exercise 2: Counter Class
// ==========================================
class Counter {

    private static int count = 0;

    public Counter() {
        count++;
    }

    public static int getCount() {
        return count;
    }
}

// ==========================================
// Exercise 3: Book Class
// ==========================================
class Book {

    String title;
    String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }
}

// ==========================================
// Exercise 4: Student Manager
// ==========================================
class StudentRecord {

    String name;
    int age;

    public StudentRecord(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayStudent() {
        System.out.println("Name: " + name
                + ", Age: " + age);
    }
}