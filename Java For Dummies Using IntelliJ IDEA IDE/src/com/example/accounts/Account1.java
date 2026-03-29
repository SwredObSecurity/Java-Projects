//Java For Dummies Listing 7-8: Hide Those Fields (Edits Listing 7-5)
package com.example.accounts;

import static java.lang.System.out;
public class Account1 {
    private String name;
    private String address;
    private double balance;
    public void display() {
        out.println(name + " (" + address + " ) has $" + balance);
    }
    public double getInterest(double percentageRate) {
        return balance * percentageRate / 100.00;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setName(String name) {
        this.name = name;
    }
}