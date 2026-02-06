// 12. Write a program that takes the current time (hours in 24-hour format) as input and prints a greeting
// based on the time (morning, afternoon, evening, or night).
import java.util.Scanner;
public class Q_12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the current hour (0-23): ");
        int hour = scanner.nextInt();

        if (hour >= 0 && hour < 12) {
            System.out.println("Good morning!");
        } else if (hour >= 12 && hour < 17) {
            System.out.println("Good afternoon!");
        } else if (hour >= 17 && hour < 21) {
            System.out.println("Good evening!");
        } else if (hour >= 21 && hour <= 23) {
            System.out.println("Good night!");
        } else {
            System.out.println("Invalid hour entered.");
        }

        scanner.close();
    }
}