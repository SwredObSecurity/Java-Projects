//Java For Dummies Listing 13-4: Using Your Custom Exception
package com.example.inventory;
import static java.lang.System.out;
import java.text.NumberFormat;
import java.util.Scanner;

public class InventoryC {
    public static void main(String [] args) {
        final double boxPrice = 3.25;
        var keyboard = new Scanner(System.in);
        var currency = NumberFormat.getCurrencyInstance();

        out.print("How many boxes do we have");
        String numBoxesIn = keyboard.next();
        try {
            int numBoxes = Integer.parseInt(numBoxesIn);
            if (numBoxes < 0) {
                throw new OutOfRangeException("You typed " + numBoxes +
                        ". There is no such thing as a negative box.");
            }

            out.print("The value is ");
            out.println(currency.format(numBoxes * boxPrice));
        } catch (NumberFormatException e){
            out.print(e.getMessage());
            out.println(" ... Cannot interpret input.");
        } catch (OutOfRangeException e) {
            out.println(e.getMessage());
        }

        keyboard.close();
    }
}
