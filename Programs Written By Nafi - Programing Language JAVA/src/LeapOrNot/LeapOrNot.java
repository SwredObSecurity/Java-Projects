package LeapOrNot;

import java.util.Scanner;

import static java.lang.System.in;
import static java.lang.System.out;

public class LeapOrNot {
    public static void main(String[] args) {
        var keyboard = new Scanner(in);
        out.print("What year is it? ");
        int year = keyboard.nextInt();
        if (year % 4 == 0) {
            out.println("It is a leap year");
        } else {
            out.println("It is not a leap year");
        }
    }
}