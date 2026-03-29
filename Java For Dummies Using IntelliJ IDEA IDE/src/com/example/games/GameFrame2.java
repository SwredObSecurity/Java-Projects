//Java For Dummies Listing 16-6: A Class with No Name (Inside a Class With a Class)
package com.example.games;
import java.awt.FlowLayout;
import java.util.Random;
import java.awt.event.*;
import javax.swing.*;

public class GameFrame2 extends JFrame{
    public static void main(String [] args) {
        new GameFrame2();
    }
    int randomNumber = new Random().nextInt(10) + 1;
    int numGuesses = 0;
    JTextField textField = new JTextField(5);
    JButton button = new JButton("Guess");
    JLabel label = new JLabel(numGuesses+" guesses");

    public GameFrame2() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        add(textField);
        add(button);
        add(label);
        button.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                String textFieldText = textField.getText();
                if (Integer.parseInt(textFieldText) == randomNumber) {
                    button.setEnabled(false);
                    textField.setText(textFieldText+" Yes!");
                    textField.setEnabled(false);
                } else {
                    textField.setText("");
                    textField.requestFocus();
                }
                numGuesses++;
                String guessWord = (numGuesses == 1) ? " guess" : " guesses";
                label.setText(numGuesses+guessWord);
            }
        });
        pack();
        setVisible(true);
    }
}
