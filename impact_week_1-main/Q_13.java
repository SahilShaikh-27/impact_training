// 13. Write a program that takes a temperature in Celsius and converts it to Fahrenheit, then checks if it is
// hot, moderate, or cold based on the temperature.

import java.util.Scanner;  
public class Q_13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsius = scanner.nextDouble();

        double fahrenheit = (celsius * 9/5) + 32;
        System.out.println("Temperature in Fahrenheit: " + fahrenheit);

        if (fahrenheit >= 86) {
            System.out.println("It's hot.");
        } else if (fahrenheit >= 60 && fahrenheit < 86) {
            System.out.println("It's moderate.");
        } else {
            System.out.println("It's cold.");
        }

        scanner.close();
    }
}