//Java For Dummies Listing 5-2: A Kinder, Gentler Guessing Game

import java.util.Random;
import java.util.Scanner;

import static java.lang.System.in;
import static java.lang.System.out;

public class DoNotTellThemTheyLost {
    public static void main(String[] args) {
        var keyboard = new Scanner(in);
        out.print("Enter an int from 1 to 10: ");

        int inputNumber = keyboard.nextInt();
        int randomNumber = new Random().nextInt();

        if (inputNumber == randomNumber) {
            out.println("*You Win*");
        }

        out.println("That was a very good guess :-)");
        out.println("The random number was " + randomNumber + ".");
        out.println("Thanks for playing");

        keyboard.close();
    }
}