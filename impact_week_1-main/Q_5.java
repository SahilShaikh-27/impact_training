// 5. A cinema offers discounts based on age:
// Children(age below 12) get a 50% discount.
// Senior citizens (age 60 and above) get a 30% discount.
// Others have to pay the full ticket price.
// Write a program to determine the final ticket price for a given age, assuming the full price is ₹20.

import java.util.Scanner;
public class Q_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        
        double fullPrice = 20.0;
        double finalPrice;
        
        if (age < 12) {
            finalPrice = fullPrice * 0.5; // 50% discount
        } else if (age >= 60) {
            finalPrice = fullPrice * 0.7; // 30% discount
        } else {
            finalPrice = fullPrice; // No discount
        }
        
        System.out.println("The final ticket price is: Rs. " + finalPrice);
        
        scanner.close();
    }
}