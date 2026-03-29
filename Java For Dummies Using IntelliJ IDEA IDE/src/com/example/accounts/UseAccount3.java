//Java For Dummies Listing 7-13: Using The Account Class
package com.example.accounts;
import com.allmycode.dummiesframe.DummiesFrame;

public class UseAccount3 {
    public static void main(String [] args) {
        var frame = new DummiesFrame("Display an Account");
        frame.addRow("Full Name: ");
        frame.addRow("Address: ");
        frame.addRow("Balance: ");
        frame.setButtonText("Display");
        frame.go();
    }
    public static String calculate(String name, String address, double balance){
        var myAccount = new Account1();
        myAccount.setName(name);
        myAccount.setAddress(address);
        myAccount.setBalance(balance);
        return myAccount.getName() + " ("+myAccount.getAddress()+") has $"+myAccount.getBalance();
    }
}