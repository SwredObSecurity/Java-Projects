package EquationGenerator;
import static java.lang.System.*;
import java.util.*;

public class EquationGenerator3 {
    public static int timeUp = 3000;

    public static void main(String[] args) {
        out.println("/ means divide    + means add   - means minus   * means multiply");
        out.print("DO YOU UNDERSTAND?");
        var keyboard = new Scanner(in);
        var myRandom = new Random();
        keyboard.nextLine();  // Waiting for user to acknowledge

        int No1, No2, opInt, ans, reply = 0;
        char opChr;
        String equation;
        char doMore;

        do {
            for (int times = 0; times < 10; times++) {
                // Generate random numbers and operators
                opInt = myRandom.nextInt(4) + 1;
                No1 = myRandom.nextInt(1000) + 1;
                No2 = myRandom.nextInt(1000) + 1;

                // Generate equation based on operator
                switch (opInt) {
                    case 1: // Addition
                        ans = No1 + No2;
                        opChr = '+';
                        equation = No1 + " " + opChr + " " + No2;
                        break;
                    case 2: // Subtraction
                        ans = No1 - No2;
                        opChr = '-';
                        equation = No1 + " " + opChr + " " + No2;
                        break;
                    case 3: // Division
                        if (No2 == 0) No2 = 1; // Prevent division by zero
                        ans = No1 / No2;
                        opChr = '/';
                        equation = No1 + " " + opChr + " " + No2;
                        break;
                    case 4: // Multiplication
                        ans = No1 * No2;
                        opChr = '*';
                        equation = No1 + " " + opChr + " " + No2;
                        break;
                    default:
                        equation = "Invalid equation.";
                        ans = 0;
                        break;
                }

                // Ask the user for the answer
                long startTime = currentTimeMillis();
                out.print("What is " + equation + "? ");

                // Simple input handling with a timeout (e.g., 10 seconds)
                while (currentTimeMillis() - startTime < timeUp) {
                    if (keyboard.hasNextInt()) {
                        reply = keyboard.nextInt();  // User has given an answer
                        break;
                    }
                }

                // If no answer was given in time
                if (currentTimeMillis() - startTime >= timeUp) {
                    out.println("\nTime is up! The correct answer is " + ans + ".");
                } else {
                    // Check if the answer is correct
                    if (reply == ans) {
                        out.println("Correct!");
                    } else {
                        out.println("Wrong! The correct answer is " + ans + ".");
                    }
                }
            }

            // Ask if the user wants to try again
            out.print("Do you want to do 10 more questions? (y/n): ");
            doMore = keyboard.findWithinHorizon(".", 0).charAt(0);
        } while (doMore == 'y');

        out.println("Thanks for playing!");
        keyboard.close();
    }
}
