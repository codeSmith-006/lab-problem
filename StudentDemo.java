import java.util.ArrayList;
import java.util.Scanner;

/*
 * ============================================
 * Class: Student
 * Demonstrates:
 *  - Encapsulation (private variables)
 *  - Getters and Setters
 *  - Validation in methods
 * ============================================
 */
class Student {
    // Private instance variables
    private int student_id;
    private String student_name;
    private ArrayList<Integer> grades;  // Stores multiple grades

    // Constructor to initialize the student
    public Student(int student_id, String student_name) {
        this.student_id = student_id;
        this.student_name = student_name;
        this.grades = new ArrayList<>();
    }

    // Getter and Setter for student_id
    public int getStudentId() {
        return student_id;
    }

    public void setStudentId(int student_id) {
        this.student_id = student_id;
    }

    // Getter and Setter for student_name
    public String getStudentName() {
        return student_name;
    }

    public void setStudentName(String student_name) {
        this.student_name = student_name;
    }

    // Method to add a grade with validation
    public void addGrade(int grade) {
        if (grade >= 0 && grade <= 100) {
            grades.add(grade);
            System.out.println("Grade " + grade + " added successfully!");
        } else {
            System.out.println("Invalid grade! Grade must be between 0 and 100.");
        }
    }

    // Method to display student information
    public void displayStudentInfo() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Student ID: " + student_id);
        System.out.println("Student Name: " + student_name);
        System.out.println("Grades: " + grades);
    }
}

/*
 * ============================================
 * Main Class: StudentDemo
 * Handles user input and interacts with Student class
 * ============================================
 */
public class StudentDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input student details
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // Consume newline

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        // Create Student object
        Student student = new Student(id, name);

        // Input grades
        System.out.print("Enter number of grades to add: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter grade " + i + ": ");
            int grade = sc.nextInt();
            student.addGrade(grade);

            // Optional: repeat input if invalid
            while (grade < 0 || grade > 100) {
                System.out.print("Enter a valid grade between 0 and 100: ");
                grade = sc.nextInt();
                student.addGrade(grade);
            }
        }

        // Display all details
        student.displayStudentInfo();

        sc.close();
    }
}
