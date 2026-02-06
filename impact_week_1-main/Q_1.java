// 1. Imagine Sai at a national park. The park has a new thrilling ride with a strict requirement that only
// people aged 12 and above, and with a height of 150 cm or more, can go on it. Write a program to
// check if Sai is eligible for the ride.
import java.util.Scanner;
public class Q_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Question 1
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        System.out.print("Enter height in cm: ");
        int height = scanner.nextInt();

        if (age >= 12 && height >= 150) {
            System.out.println("Sai is eligible for the ride.");
        } else {
            System.out.println("Sai is not eligible for the ride.");
        }

        // Additional questions can be implemented similarly
    }
}















