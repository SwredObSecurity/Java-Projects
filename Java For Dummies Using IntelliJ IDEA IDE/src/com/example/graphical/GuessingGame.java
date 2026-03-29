//Java For Dummies Listing 7-12: I'm thinking of a number
package com.example.graphical;
import com.allmycode.dummiesframe.DummiesFrame;
import java.util.Random;

public class GuessingGame {
    public static void main(String [] args) {
        var frame = new DummiesFrame("Guessing Game");
        frame.addRow("Enter an int from 1 to 10");
        frame.setButtonText("Submit your guess");
        frame.go();
    }
    public static String calculate(int inputNumber) {
        var random = new Random();
        int randomNumber = random.nextInt(10) + 1;

        if (inputNumber == randomNumber) {
            return "You Win!";
        } else {
            return " You lose. The random number was "+randomNumber+".";
        }
    }
}
