
import java.text.NumberFormat;
import java.util.Scanner;

import static java.lang.System.out;

public class BetterProcessData {
    public static void main(String[]args) {
        var keyboard = new Scanner(System.in);
        double unitPrice;
        int quantity;
        boolean taxable;

        NumberFormat currency = NumberFormat.getCurrencyInstance();

        out.print("Unit Price: ");
        unitPrice = keyboard.nextDouble();
        out.print("Quantity: ");
        quantity = keyboard.nextInt();
        out.print("Taxable? (True/False) ");
        taxable = keyboard.nextBoolean();

        double total = unitPrice * quantity;
        if (taxable) {
            total = total * 1.05;
        }

        String niceTotal = currency.format(total);
        out.print("Total: ");
        out.println(niceTotal);

        keyboard.close();
    }

}
