// 3. A teacher wants a quick way to check a student's grade based on marks:
// If the marks are 90 or above, the grade is 'A'.
// If the marks are between 80 and 89, the grade is 'B'.
// If the marks are between 70 and 79, the grade is 'C'.
// If the marks are between 60 and 69, the grade is 'D'.
// If the marks are below 60, the grade is 'F'.
// Write a program to assign a grade based on the student's marks.

import java.util.Scanner;
public class Q_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the student's marks: ");
        int marks = scanner.nextInt();
        
        char grade;
        
        if (marks >= 90) {
            grade = 'A';
        } else if (marks >= 80) {
            grade = 'B';
        } else if (marks >= 70) {
            grade = 'C';
        } else if (marks >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }
        
        System.out.println("The student's grade is: " + grade);
        
        scanner.close();
    }
}