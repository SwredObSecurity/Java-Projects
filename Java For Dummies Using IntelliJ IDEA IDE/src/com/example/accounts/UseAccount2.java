//Java For Dummies Listing 7-9: Calling Accessor Methods
package com.example.accounts;
import static java.lang.System.out;

public class UseAccount2 {
    public static void main(String [] args) {
        var myAccount = new Account1();
        var yourAccount = new Account1();

        myAccount.setName("Barry Burd");
        myAccount.setAddress("222 Cyberspace Lane");
        myAccount.setBalance(24.02);

        yourAccount.setName("Jane Q. Public");
        yourAccount.setAddress("111 Consumer Street");
        yourAccount.setBalance(55.63);

        out.println(myAccount.getName()+" ("+myAccount.getAddress()+" ) has $"+myAccount.getBalance());
        out.println(yourAccount.getName()+" ("+yourAccount.getAddress()+" ) has $"+yourAccount.getBalance());
    }
}