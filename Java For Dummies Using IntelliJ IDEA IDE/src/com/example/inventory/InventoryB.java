//Java For Dummies Listing 13-2: A Hero Counts Boxes
package com.example.inventory;
import static java.lang.System.out;
import java.text.NumberFormat;
import java.util.Scanner;

public class InventoryB {
    public static void main(String [] args) {
        final double boxPrice = 3.25;
        var keyboard = new Scanner(System.in);
        var currency = NumberFormat.getCurrencyInstance();

        try {
            out.print("how many boxes do we have?");
            String boxesIN = keyboard.next();
            int boxesIn = Integer.parseInt(boxesIN);

            out.println("The Value is " + currency.format(boxesIn * boxPrice));

        } catch (NumberFormatException e) {
            out.println(e.getMessage()+" ...Cannot interpret input.");
        }
        keyboard.close();
    }
}