//Java For Dummies Listing 16-3: Displaying the Local Currency
//and
//Java For Dummies Listing 16-4: Calling The Code in Listing 16-3
package com.example.money;
import java.text.NumberFormat;
import java.util.Locale;
import java.awt.event.*;
import javax.swing.*;
import java.awt.*;

public class MoneyFrame extends JFrame implements ItemListener, KeyListener, MouseListener{
    public static void main(String [] args) {
        new MoneyFrame();
    }
    JComboBox<String> combo = new JComboBox<>();
    JLabel fromCurrencySymbol = new JLabel(" ");
    JTextField textField = new JTextField(5);
    JLabel resultLabel = new JLabel(" ");
    NumberFormat currencyUS = NumberFormat.getCurrencyInstance(Locale.US);
    NumberFormat currencyUK = NumberFormat.getCurrencyInstance(Locale.UK);

    public MoneyFrame() {
        setLayout(new FlowLayout(FlowLayout.LEFT));

        combo.addItem("US to UK");
        combo.addItem("UK to US");
        add(combo);
        add(fromCurrencySymbol);
        textField.setText("0.00");
        add(textField);
        add(resultLabel);
        combo.addItemListener(this);
        textField.addKeyListener(this);
        resultLabel.addMouseListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 100);
        setVisible(true);
    }
    void setResultText() {
        String fromCurrency = "";
        String amountString = "";
        final double dollarToPound = 0.74;

        try {
            double amount = Double.parseDouble(textField.getText());

            if (combo.getSelectedItem().equals("US to UK")) {
                amountString =
                        "=" + currencyUK.format(amount * dollarToPound);
                fromCurrency = "$";
            }
            if (combo.getSelectedItem().equals("UK to US")) {
                amountString =
                        "=" + currencyUS.format(amount / dollarToPound);
                fromCurrency = "£";
            }
        } catch (NumberFormatException e) {
            amountString = "Bad value "+e.getMessage();
        }
        fromCurrencySymbol.setText(fromCurrency);
        resultLabel.setText(amountString);
    }

    @Override
    public void itemStateChanged(ItemEvent e) {
        setResultText();
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
        setResultText();
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        resultLabel.setForeground(Color.RED);
    }

    @Override
    public void mouseExited(MouseEvent e) {
        resultLabel.setForeground(Color.BLACK);
    }
}