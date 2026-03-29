package MakeChange;

import java.util.Scanner;

import static java.lang.System.in;
import static java.lang.System.out;

public class MakeChange {
    public static void main(String[] args) {
        var keyboard = new Scanner(in);
        out.print("How many pounds do you have?");
        double reply = keyboard.nextDouble();
        int total = (int) (reply*100);
        int n50 = total /5000;
        int whatleft = total %5000;

        int n20 = whatleft /2000;
        whatleft = whatleft %2000;

        int n10 = whatleft /1000;
        whatleft = whatleft % 1000;

        int n5 = whatleft /500;
        whatleft = whatleft %500;

        int c200 = whatleft /200;
        whatleft = whatleft %200;

        int c100 = whatleft /100;
        whatleft = whatleft %100;

        int c50 = whatleft /50;
        whatleft = whatleft %50;

        int c20 = whatleft /20;
        whatleft = whatleft %20;

        int c10 = whatleft /10;
        whatleft = whatleft %10;

        int c5 = whatleft /5;
        whatleft = whatleft %5;

        int c2 = whatleft /2;
        whatleft = whatleft %2;

        int c1 = whatleft ;

        out.println("From £"+reply+" pounds you get:");

        out.println(n50+"£50 notes");
        out.println(n20+"£20 notes");
        out.println(n10+"£10 notes");
        out.println(n5+"£5 notes");
        out.println(c200+"£2 coins");
        out.println(c100+"£1 coins");
        out.println(c50+"50p coins");
        out.println(c20+"20p coins");
        out.println(c10+"10p coins");
        out.println(c5+"5p coins");
        out.println(c2+"2p coins");
        out.println(c1+"1p coins");
    }
}