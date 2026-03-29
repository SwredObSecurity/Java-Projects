//Java For Dummies Listing 7-11: A Really Simple Calculator
package com.example.graphical;
import com.allmycode.dummiesframe.DummiesFrame;

public class Addition {
    public static void main(String [] args) {
        var frame = new DummiesFrame("Adding Machine");
        frame.addRow("First Number: ");
        frame.addRow("Second Number: ");
        frame.setButtonText("Sum");
        frame.go();
    }
    public static int calculate(int firstnumber, int secondnumber) {
        return firstnumber+secondnumber;
    }
}