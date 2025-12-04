import java.io.*;

public class Student {
    private String name;
    private int rollNumber;
    private double marks;

    // Constructor
    public Student(String name, int rollNumber, double marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Method to write student details to a file using PrintStream
    public void writeToFile(String filename) {
        try (PrintStream ps = new PrintStream(new FileOutputStream(filename, true))) {
            ps.println("Student Details:");
            ps.println("Name: " + name);
            ps.println("Roll Number: " + rollNumber);
            ps.println("Marks: " + marks);
            ps.println("----------------------");
            System.out.println("Student data written to " + filename);
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student("Parshant Choudhary", 1, 100);
        Student s2 = new Student("Rahul", 2, 99);

        s1.writeToFile("student.txt");
        s2.writeToFile("student.txt");
    }
}