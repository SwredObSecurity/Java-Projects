import java.text.NumberFormat;
import static java.lang.System.out;

public class GoodAccount {
    String lastname;
    int id;
    double balance;

    double getInterest(double rate) {
        double interest;

        out.print("Adding ");
        out.print(rate);
        out.println(" percent...");

        interest = balance * (rate / 100.0);
        return interest;
    }

    void display() {
        var currency = NumberFormat.getCurrencyInstance();

        out.print("The account with the last name ");
        out.print(lastname);
        out.print(" and ID number ");
        out.print(id);
        out.print(" has balance ");
        out.println(currency.format(balance));
    }
}