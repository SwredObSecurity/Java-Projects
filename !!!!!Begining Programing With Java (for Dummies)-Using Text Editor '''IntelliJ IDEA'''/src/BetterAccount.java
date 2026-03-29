import java.util.Random;
import java.text.NumberFormat;
import static java.lang.System.out;

public class BetterAccount {
    String lastname;
    int id;
    double balance;

    void fillWithData() {
        var myRandom = new Random();
        lastname = "" +

                (char) (myRandom.nextInt(26) + 'A') +
                (char) (myRandom.nextInt(26) + 'a') +
                (char) (myRandom.nextInt(26) + 'a') ;

        id = myRandom.nextInt(10000);
        balance = myRandom.nextInt(10000);
    }

    void display() {
        var currency = NumberFormat.getCurrencyInstance();

        out.print("The account with the last name ");
        out.print(lastname);
        out.print(" and ID number ");
        out.print(id);
        out.print("Has balance ");
        out.println(currency.format(balance));
    }
}