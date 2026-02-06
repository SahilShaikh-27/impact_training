// 7. A local shop offers discounts based on the total purchase amount:
// If the purchase is ₹1000 or more, you get a 10% discount.
// If the purchase is ₹2000 or more, you get a 20% discount.
// If the purchase is ₹3000 or more, you get a 30% discount.
// Write a program that calculates the final price after applying the discount.

import java.util.Scanner;
public class Q_7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the total purchase amount: ₹");
        double purchaseAmount = scanner.nextDouble();
        
        double finalPrice;
        
        if (purchaseAmount >= 3000) {
            finalPrice = purchaseAmount * 0.7;
        } else if (purchaseAmount >= 2000) {
            finalPrice = purchaseAmount * 0.8;
        } else if (purchaseAmount >= 1000) {
            finalPrice = purchaseAmount * 0.9;
        } else {
            finalPrice = purchaseAmount;
        }
        
        System.out.println("The final price after discount is: ₹" + finalPrice);
        
        scanner.close();
    }
}