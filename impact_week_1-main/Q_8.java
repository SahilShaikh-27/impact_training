// 8. A school is planning to conduct a special celebration every leap year. Write a program to check if a
// given year is a leap year. The rules for leap years are:
// A year is a leap year if it is divisible by 4.
// However, if the year is divisible by 100, it is not a leap year unless it is also divisible by 400.
import java.util.Scanner;
public class Q_8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a year: ");
        int year = scanner.nextInt();
        
        boolean isLeapYear;
        
        if (year % 4 == 0) {
            if (year % 100 == 0) {
                isLeapYear = (year % 400 == 0);
            } else {
                isLeapYear = true;
            }
        } else {
            isLeapYear = false;
        }
        
        if (isLeapYear) {
            System.out.println(year + " is a leap year.");
        } else {
            System.out.println(year + " is not a leap year.");
        }
        
        scanner.close();
    }
}