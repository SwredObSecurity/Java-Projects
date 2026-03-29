//Java For Dummies Listing 7-7: Making Your Numbers Look Right
package com.example.accounts;
import static java.lang.System.out;

public class UseAccount1 {
    public static void main(String [] args) {
    var myAccount = new Account();
    var yourAccount = new Account();

    myAccount.balance = 24.02;
    yourAccount.balance = 55.63;

    double myInterest = myAccount.getInterest(5.00);
    double yourInterest = yourAccount.getInterest(7.00);

    out.printf("$%4.2f\n", myInterest);
    out.printf("$%5.2f\n", myInterest);
    out.printf("$%.2f\n", myInterest);
    out.printf("$%3.2f\n", myInterest);
    out.printf("$%.2f\n $%.2f\n", myInterest, yourInterest);
    }
}
