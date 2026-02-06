// 2. Imagine Ram borrowed abookfromthelibrary but returned it late. The library has the following rule:
// If he turns the bookwithin 5 days of the due date, the fine is ₹5.
// If he returns it between 6 to 10 days late, the fine is ₹10.
// If it's more than 10 days late, the fine is ₹15.
// Write a program to calculate the fine based on the number of late days.
public class Q_2 {
    public static void main(String[] args) {
        int lateDays = 7; // Example input, you can change this value to test different scenarios
        int fine;

        if (lateDays <= 5) {
            fine = 5;
        } else if (lateDays <= 10) {
            fine = 10;
        } else {
            fine = 15;
        }

        System.out.println("The fine for returning the book late by " + lateDays + " days is: ₹" + fine);
    }
}