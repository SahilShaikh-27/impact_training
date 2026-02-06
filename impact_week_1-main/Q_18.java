// 18. Write a program that checks if the input password matches a predefined password.
import java.util.Scanner;
public class Q_18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String predefinedPassword = "password123";
        System.out.print("Enter your password: ");
        String inputPassword = scanner.nextLine();
        if (inputPassword.equals(predefinedPassword)) {
            System.out.println("Access granted.");
        } else {
            System.out.println("Access denied. Incorrect password.");
        }
        scanner.close();
    }
}