package ATM;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class Card {

    private final String name;
    private double balance;
    private final long cardNo;
    private int pin;

    public Card(String name, double balance, long cardNo, int pin) throws FileNotFoundException {

        this.name = name;
        this.balance = balance;
        this.cardNo = cardNo;
        this.pin = pin;
    }

    public double getBalance(){
        return balance;
    }

    public long getCardNo(){
        return cardNo;
    }

    public int getPin(){
        return pin;
    }

    public boolean same(long cardNo, int pin){
        return this.cardNo == cardNo && this.pin == pin;
    }

    public void setBalance(double balance) throws FileNotFoundException {
        this.balance = balance;
        writeFile();
    }

    public void setPin(int pin) throws FileNotFoundException {
        this.pin = pin;
        writeFile();
    }

    private void writeFile() throws FileNotFoundException {

        PrintWriter writer = new PrintWriter("D:\\Java Coding Nafi\\Programs Written By Nafi - Programing Language JAVA\\src\\DataFiles\\" + name + ".txt");

        writer.println(name);
        writer.println(balance);
        writer.println(cardNo);
        writer.println(pin);

        writer.close();
    }
}