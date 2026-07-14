/*
 * Java Number Guessing Game
 * The computer tries to guess the number chosen by the user.
 * Developed as part of an introductory programming course.
 */

package pck;

import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the last two digits of the student number: ");
        int lastTwoDigits = input.nextInt();

        int lowerBound = 0;
        int upperBound;
        int guess;
        int answer;
        int guessCount = 0;
        boolean gameRunning = true;

        if (lastTwoDigits >= 0 && lastTwoDigits <= 25) {
            upperBound = 10 * lastTwoDigits;
        } else if (lastTwoDigits <= 50) {
            upperBound = 5 * lastTwoDigits;
        } else if (lastTwoDigits <= 75) {
            upperBound = 2 * lastTwoDigits;
        } else {
            upperBound = lastTwoDigits;
        }

        System.out.println();
        System.out.println("=== Number Guessing Game ===");
        System.out.println("Guess a number between " + lowerBound + " and " + upperBound + ".");
        System.out.println("The computer will try to guess your number.");
        System.out.println();

        while (gameRunning) {

            guess = (int) (Math.random() * (upperBound - lowerBound + 1)) + lowerBound;
            guessCount++;

            System.out.println("Current range: " + lowerBound + " - " + upperBound);
            System.out.println("Computer guess: " + guess);
            System.out.println("1 - My number is smaller");
            System.out.println("2 - My number is larger");
            System.out.println("3 - Correct guess");
            System.out.print("Your answer: ");

            answer = input.nextInt();

            while (answer < 1 || answer > 3) {
                System.out.print("Please enter only 1, 2 or 3: ");
                answer = input.nextInt();
            }

            if (answer == 1) {
                upperBound = guess - 1;
            } else if (answer == 2) {
                lowerBound = guess + 1;
            } else {
                System.out.println();
                System.out.println("Correct guess!");
                System.out.println("Total guesses: " + guessCount);
                gameRunning = false;
            }

            if (gameRunning && lowerBound > upperBound) {
                System.out.println();
                System.out.println("Inconsistent answers detected.");
                System.out.println("Game terminated.");
                gameRunning = false;
            }

            System.out.println();
        }

        input.close();
    }
}