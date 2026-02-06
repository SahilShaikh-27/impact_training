// 9. A bank offers a loan only to customers who meet certain conditions:
// The customer's salary should be ₹3000 or more.
// They should have a minimum credit score of 700.
// Write a program that checks if a customer is eligible for the loan.

import java.util.Scanner;
public class Q_9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter your salary: ₹");
        double salary = scanner.nextDouble();
        
        System.out.print("Enter your credit score: ");
        int creditScore = scanner.nextInt();
        
        boolean isEligible = (salary >= 3000) && (creditScore >= 700);
        
        if (isEligible) {
            System.out.println("Congratulations! You are eligible for the loan.");
        } else {
            System.out.println("Sorry, you do not meet the eligibility criteria for the loan.");
        }
        
        scanner.close();
    }
}