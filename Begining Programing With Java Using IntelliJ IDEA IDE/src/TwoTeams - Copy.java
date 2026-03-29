import java.util.Scanner;

import static java.lang.System.out;

import static java.lang.System.in;

public class TwoTeams {
    public static void main(String[]args) {
        var keyboard = new Scanner(in);
        int hankees, socks;

        out.print("Hankees and Socks scores?");
        hankees = keyboard.nextInt();
        socks = keyboard.nextInt();
        out.println();

        if (hankees > socks) {
            out.print("Hankees: ");
            out.println(hankees);
            out.print("Socks: ");
            out.println(socks);

        } else {
            out.print("Socks: ");
            out.println(socks);
            out.print("Hankees: ");
            out.println(hankees);
        }
        keyboard.close();
    }

}
