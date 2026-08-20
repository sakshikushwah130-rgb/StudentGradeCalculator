import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Student details
        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter number of subjects: ");
        int subjects = sc.nextInt();

        int total = 0;

        // Taking marks for each subject
        for (int i = 1; i <= subjects; i++) {
            System.out.print("Enter marks for Subject " + i + " (out of 100): ");
            int marks = sc.nextInt();

            // Validate marks
            while (marks < 0 || marks > 100) {
                System.out.println("Invalid marks! Enter marks between 0 and 100.");
                System.out.print("Enter marks again: ");
                marks = sc.nextInt();
            }

            total += marks;
        }

        // Calculate average percentage
        double percentage = (double) total / subjects;

        // Assign grade
        char grade;

        if (percentage >= 90) {
            grade = 'A';
        } else if (percentage >= 80) {
            grade = 'B';
        } else if (percentage >= 70) {
            grade = 'C';
        } else if (percentage >= 60) {
            grade = 'D';
        } else if (percentage >= 50) {
            grade = 'E';
        } else {
            grade = 'F';
        }

        // Display result
        System.out.println("\n===== STUDENT RESULT =====");
        System.out.println("Student Name : " + name);
        System.out.println("Total Marks  : " + total + "/" + (subjects * 100));
        System.out.printf("Percentage   : %.2f%%\n", percentage);
        System.out.println("Grade        : " + grade);

        if (grade == 'F') {
            System.out.println("Result       : FAIL");
        } else {
            System.out.println("Result       : PASS");
        }

        System.out.println("==========================");

        sc.close();
    }
}