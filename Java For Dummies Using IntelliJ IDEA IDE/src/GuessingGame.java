//Java For Dummies Listing 5-1: A Guessing Game

import java.util.Random;
import java.util.Scanner;

import static java.lang.System.in;
import static java.lang.System.out;

public class GuessingGame {
    public static void main(String[] args) {
        var keyboard = new Scanner(in);

        out.print("Enter an int from 1 - 10.");

        int inputNumber = keyboard.nextInt();
        int randomNumber = new Random().nextInt(10) + 1;

        if (inputNumber == randomNumber) {
            out.println("""
                    **********
                    *You Win.*
                    **********""");
        } else {
            out.println("You Lose.");
            out.print("The random number was ");
            out.print(randomNumber);
        }
        out.println("Thank you for playing.");
        keyboard.close();
    }
}
