import java.util.Scanner;

import static java.lang.System.out;

public class ProcessPurchase {
    public static void main(String[]args) {
        var keyboard = new Scanner(System.in);
        Purchase onePurchase = new Purchase();

        out.print("Unit price: ");
        onePurchase.unitPrice = keyboard.nextDouble();
        out.print("Quantity :");
        onePurchase.quantity = keyboard.nextInt();
        out.print("Taxable? (true/false)");
        onePurchase.taxable = keyboard.nextBoolean();

        double total = onePurchase.unitPrice * onePurchase.quantity;
        if (onePurchase.taxable) {
            total = total * 1.05;
        }
        out.print("Total: ");
        out.println(total);

        keyboard.close();
    }

}
