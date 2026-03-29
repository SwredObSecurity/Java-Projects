//Java For Dummies Listing 4-2: A program that uses variable:"amountInAccount"
public class Millionaire {
    public static void main(String[] args) {
        double amountInAccount;

        amountInAccount = 50.22;
        amountInAccount = amountInAccount + 1000000.00;

        java.lang.System.out.print("You have $");
        java.lang.System.out.print(amountInAccount);
        java.lang.System.out.println(" in your account.");
    }
}
