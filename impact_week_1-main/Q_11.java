// 11. Write a program to simulate a simple ATM that allows the user to check the balance, withdraw
// money, and deposit money using conditional statements.

import java.util.Scanner;
public class Q_11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double balance = 1000.00;

        System.out.println("Welcome to the ATM!");
        System.out.println("1. Check Balance");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Deposit Money");
        System.out.print("Please select an option (1-3): ");
        int option = scanner.nextInt();

        switch (option) {
            case 1:
                System.out.println("Your current balance is: $" + balance);
                break;
            case 2:
                System.out.print("Enter amount to withdraw: ");
                double withdrawAmount = scanner.nextDouble();
                if (withdrawAmount > balance) {
                    System.out.println("Insufficient funds.");
                } else {
                    balance -= withdrawAmount;
                    System.out.println("You have withdrawn: $" + withdrawAmount);
                    System.out.println("Your new balance is: $" + balance);
                }
                break;
            case 3:
                System.out.print("Enter amount to deposit: ");
                double depositAmount = scanner.nextDouble();
                balance += depositAmount;
                System.out.println("You have deposited: $" + depositAmount);
                System.out.println("Your new balance is: $" + balance);
                break;
            default:
                System.out.println("Invalid option selected.");
        }

        scanner.close();
    }
}