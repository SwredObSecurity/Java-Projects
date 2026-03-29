//Java For Dummies Listing 13-1: Counting Boxes
package com.example.inventory;
import static java.lang.System.out;
import java.text.NumberFormat;
import java.util.Scanner;

public class InventoryA {
    public static void main(String [] args) {
        final double boxPrice = 3.25;
        var keyboard = new Scanner(System.in);
        var currency = NumberFormat.getCurrencyInstance();

        out.print("how many boxes do we have?");
        String boxesIN = keyboard.next();
        int boxesIn = Integer.parseInt(boxesIN);

        out.println("The Value is "+currency.format(boxesIn * boxPrice));

        keyboard.close();
    }
}