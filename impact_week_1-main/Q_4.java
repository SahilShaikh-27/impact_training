// 4. Imagine Abhi is building a weather station, and he want to display a message based on the current
// temperature:
// If the temperature is below 0°C, it's "Freezing".
// If it's between 0°C and 10°C, it's "Very Cold".
// If it's between 11°C and 20°C, it's "Cold".
// If it's between 21°C and 30°C, it's "Warm".
// If it's above 30°C, it's "Hot".
// Write a program to check the temperature status.

import java.util.Scanner;
public class Q_4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the current temperature in °C: ");
        int temperature = scanner.nextInt();
        
        String status;
        
        if (temperature < 0) {
            status = "Freezing";
        } else if (temperature <= 10) {
            status = "Very Cold";
        } else if (temperature <= 20) {
            status = "Cold";
        } else if (temperature <= 30) {
            status = "Warm";
        } else {
            status = "Hot";
        }
        
        System.out.println("The temperature status is: " + status);
        
        scanner.close();
    }
}