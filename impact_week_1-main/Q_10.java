// 10. A company gives bonuses to employees based on their years of service:
// Less than 5 years: No bonus.
// 5 to 10 years: 10% of their annual salary.
// More than 10 years: 20% of their annual salary.
// Write a program that calculates the bonus based on years of service.

import java.util.Scanner;
public class Q_10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter years of service: ");
        int yearsOfService = scanner.nextInt();
        System.out.print("Enter annual salary: ");
        double annualSalary = scanner.nextDouble();

        double bonus = 0;

        if (yearsOfService < 5) {
            bonus = 0;
        } else if (yearsOfService >= 5 && yearsOfService <= 10) {
            bonus = 0.10 * annualSalary;
        } else {
            bonus = 0.20 * annualSalary;
        }

        System.out.println("The bonus is: " + bonus);
        scanner.close();
    }
}