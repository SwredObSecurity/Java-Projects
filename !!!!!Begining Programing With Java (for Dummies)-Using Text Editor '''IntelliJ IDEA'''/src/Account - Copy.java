import java.text.NumberFormat;
import static java.lang.System.out;

public class Account {
    String lastname;
    int id;
    double balance;

    void display() {
        var currency = NumberFormat.getCurrencyInstance();

        out.print("The account with last name ");
        out.print(lastname);
        out.print(" and ID number " );
        out.print(id);
        out.print( " has balance ");
        out.print(currency.format(balance));
        out.println();
    }
}