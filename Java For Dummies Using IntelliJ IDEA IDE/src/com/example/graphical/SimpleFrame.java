//Java For Dummies Listing 9-9: Defining a Frame
package com.example.graphical;
import javax.swing.JFrame;
import java.awt.*;

public class SimpleFrame extends JFrame{
    public SimpleFrame() {
        setTitle("Don't click the button!");
        setLayout(new FlowLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        add(new Button("Panic!"));
        setSize(300, 100);
        setVisible(true);
    }
}