//Java For Dummies Listing 7-1: What It Means to Be an Account
//and
//Java For Dummies Listing 7-3: An Account Displays Itself (Edits the original Listing 7-1)
//and
//Java For Dummies Listing 7-5: An Account That Calculates Its Own Interest (Edits Listing 7-3)
package com.example.accounts;

import static java.lang.System.out;
public class Account {
    String name;
    String address;
    double balance;
    public void display() {
        out.println(name + " (" + address + " ) has $" + balance);
    }
        public double getInterest(double percentageRate) {
            return balance * percentageRate / 100.00;
        }
}