import java.util.Scanner;

import static java.lang.System.out;

public class ProcessData {
    public static void main(String[]args) {
        var keyboard = new Scanner(System.in);
        double unitPrice;
        int quantity;
        boolean taxable;

        out.print("Unit price: ");
        unitPrice = keyboard.nextDouble();
        out.print("Quantity :");
        quantity = keyboard.nextInt();
        out.print("Taxable? (true/false)");
        taxable = keyboard.nextBoolean();

        double total = unitPrice * quantity;
        if (taxable) {
            total = total * 1.05;
        }
        out.print("Total: ");
        out.println(total);

        keyboard.close();
    }

}
