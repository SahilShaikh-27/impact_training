// 6. Imagine Mahesh is playing a game where he haveto guess a magic number.The game gives you
// hints:
// If the guessed number is less than the magic number, it prints "Too low!"
// If it's higher, it prints "Too high!"
// If it's correct, it congratulates you.
// Write a program to simulate one guess.

import java.util.Scanner;
public class Q_6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int magicNumber = 42;
        
        System.out.print("Guess the magic number: ");
        int guessedNumber = scanner.nextInt();
        
        if (guessedNumber < magicNumber) {
            System.out.println("Too low!");
        } else if (guessedNumber > magicNumber) {
            System.out.println("Too high!");
        } else {
            System.out.println("Congratulations! You've guessed the magic number!");
        }
        
        scanner.close();
    }
}