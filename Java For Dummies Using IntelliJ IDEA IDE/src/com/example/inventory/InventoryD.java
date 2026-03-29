//Java For Dummies Listing 13-6: Catch Me If You Can
package com.example.inventory;
import static java.lang.System.out;
import java.text.NumberFormat;
import java.util.Scanner;

public class InventoryD {
    public static void main(String [] args) {
        final double boxPrice = 3.25;
        final int maxBoxes = 1000;
        var keyboard = new Scanner(System.in);
        var currency = NumberFormat.getCurrencyInstance();

        out.print("How many boxes do we have?");
        String numBoxesIn = keyboard.next();

        try {
            int numBoxes = Integer.parseInt(numBoxesIn);

            if (numBoxes < 0) {
                throw new OutOfRangeException("You typed "+numBoxes+". There is no such thing as a negative box.");
            }
            if (numBoxes > maxBoxes) {
                throw new NumberTooLargeException(numBoxes+" is larger than the maximum of "+maxBoxes);
            }

            out.print("The value is ");
            out.println(currency.format(numBoxes * boxPrice));
        } catch (NumberFormatException e) {
            out.println(e.getMessage() + "... Cannot interpret input.");
        } catch (OutOfRangeException e) {
            out.println(e.getMessage());
        } catch (Exception e) {
            out.println(e.getMessage());
        }

        out.println("That is that.");
        keyboard.close();
    }
}