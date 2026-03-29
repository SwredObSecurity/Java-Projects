//Java For Dummies Listing 7-2: Dealing with Account Objects
//and
//Java For Dummies Listing 7-4: Using the Improved Account Class (Edits the original code of Listing 7-2)
//and
//Java For Dummies Listing 7-6: Calculating Interest (Edits Listing 7-4)
package com.example.accounts;

import static java.lang.System.out;

public class UseAccount {
    public static void main(String [] args) {
        var myAccount = new Account();
        var yourAccount = new Account();

        myAccount.name = "Barry Burd";
        myAccount.address = "222 Cyberspace Lane";
        myAccount.balance = 24.22;

        yourAccount.name = "Jane Q. Public";
        yourAccount.address = "111 Consumer Street";
        yourAccount.balance = 55.63;

        out.println(myAccount.name+" ("+myAccount.address+") has $"+myAccount.balance);
        out.println(yourAccount.name+" ("+yourAccount.address+") has $"+yourAccount.balance);
        myAccount.display();
        out.println(" plus $"+myAccount.getInterest(5.00)+" interest ");

        yourAccount.display();
        double yourInterestRate = 7.00;
        out.println(" plus $"+yourAccount.getInterest(yourInterestRate)+" interest ");
    }
}