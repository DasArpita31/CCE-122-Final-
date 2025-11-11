import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private int student_id;
    private String student_name;
    private ArrayList<Double> grades;

    public Student(int id, String name) {
        this.student_id = id;
        this.student_name = name;
        this.grades = new ArrayList<>();
    }

    public int getStudentId() {
        return student_id;
    }

    public void setStudentId(int student_id) {
        this.student_id = student_id;
    }

    public String getStudentName() {
        return student_name;
    }

    public void setStudentName(String student_name) {
        this.student_name = student_name;
    }

    public void addGrade(double grade) {
        if (grade >= 0 && grade <= 100) {
            grades.add(grade);
            System.out.println("Grade " + grade + " added successfully.");
        } else {
            System.out.println("Invalid grade. Please enter a grade between 0 and 100.");
        }
    }

    public void displayGrades() {
        System.out.println("Grades for " + student_name + ": " + grades);
    }

    public double getAverageGrade() {
        if (grades.isEmpty()) return 0;
        double sum = 0;
        for (double g : grades) sum += g;
        return sum / grades.size();
    }
}

public class StudentTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // User input for student details
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        Student student = new Student(id, name);

        // Input grades
        System.out.print("How many grades do you want to enter? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter grade #" + (i + 1) + ": ");
            double grade = sc.nextDouble();
            student.addGrade(grade);
        }

        // Display student info and grades
        System.out.println("\nStudent ID: " + student.getStudentId());
        System.out.println("Student Name: " + student.getStudentName());
        student.displayGrades();
        System.out.println("Average Grade: " + student.getAverageGrade());

        sc.close();
    }
}
