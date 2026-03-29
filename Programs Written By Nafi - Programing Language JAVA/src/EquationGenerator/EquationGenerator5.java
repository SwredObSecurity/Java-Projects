package EquationGenerator;
import static java.lang.System.*;
import java.util.*;

public class EquationGenerator5 {
    public static void main(String[] args) {
        out.println("/ means divide    + means add   - means minus   * means multiply");
        out.print("DO YOU UNDERSTAND? ");
        var keyboard = new Scanner(in);
        keyboard.nextLine();  // Waiting for user to acknowledge

        var myRandom = new Random();
        char doMore;

        do {
            for (int times = 0; times < 10; times++) {
                int No1, No2, opInt, ans, reply = -1;
                char opChr;
                String equation;

                // Generate random numbers and operators
                opInt = myRandom.nextInt(4) + 1;
                No1 = myRandom.nextInt(100) + 1;
                No2 = myRandom.nextInt(100) + 1;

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

                // Display the equation and ask for the answer
                out.print("What is " + equation + "? ");
                long startTime = System.currentTimeMillis();
                boolean answered = false;

                // Wait for answer or timeout
                while (System.currentTimeMillis() - startTime < 2000) {
                    if (keyboard.hasNextInt()) {
                        reply = keyboard.nextInt();
                        answered = true;
                        break;  // Exit the loop once the user answers
                    }
                }

                // If no answer given in 10 seconds, print timeout message
                if (!answered) {
                    out.println("\nTime is up! The correct answer is " + ans + ".");
                } else {
                    // If answered, check the answer
                    if (reply == ans) {
                        out.println("Correct!");
                    } else {
                        out.println("Wrong! The correct answer is " + ans + ".");
                    }
                }
            }

            // Ask if the user wants to do 10 more questions
            out.print("Do you want to do 10 more questions? (y/n): ");
            doMore = keyboard.nextLine().charAt(0);  // Fix input handling

        } while (doMore == 'y');

        out.println("Thanks for playing!");
        keyboard.close();
    }
}
