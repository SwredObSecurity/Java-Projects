//Java For Dummies Listing 6-1: A Repeating Guessing Game

import java.util.Random;
import java.util.Scanner;

import static java.lang.System.in;
import static java.lang.System.out;

public class GuessAgain {
    public static void main(String[] args) {
        var keyboard = new Scanner(in);
        int randomNumber = new Random().nextInt();
        int numberOfGuesses = 0;

        out.println("************");
        out.println("Welcome to the guessing game");
        out.println("************");
        out.println();

        out.print("Enter an int from 1 to 10");
        int inputNumber = keyboard.nextInt();
        numberOfGuesses++;

        while (inputNumber != randomNumber) {
            out.println();
            out.println("Try again ...");
            out.print("Enter an int from 1 to 10");
            inputNumber = keyboard.nextInt();
            numberOfGuesses++;
        }
        out.println("You win after " + numberOfGuesses + " guesses");

        keyboard.close();
    }
}