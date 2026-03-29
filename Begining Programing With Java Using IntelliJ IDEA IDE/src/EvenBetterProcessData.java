import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;
import static java.lang.System.out;
import static java.lang.System.in;

public class EvenBetterProcessData {

    public static void main(String[]args) {
        var keyboard = new Scanner(in);
        keyboard.useLocale(Locale.FRANCE);

        double unitPrice;
        int quantity;
        boolean taxable;

        var currency = NumberFormat.getCurrencyInstance(Locale.FRANCE);

        out.print("Unit Price: ");
        unitPrice = keyboard.nextDouble();
        out.print("Quantity: ");
        quantity = keyboard.nextInt();
        out.print("Taxable? (True/False)");
        taxable = keyboard.nextBoolean();

        double total = unitPrice * quantity;
        if (taxable) {
            total = total * 1.05;
        }

        String niceTotal = currency.format(total);
        out.print("Total: ");
        out.print(niceTotal);

        keyboard.close();
    }
}