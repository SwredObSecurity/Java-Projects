//Java For Dummies Listing 5-8: "A la rechcherche du temps perdu"

import java.util.Scanner;

import static java.lang.System.in;
import static java.lang.System.out;

public class TheVeryOldSwitcheroo {
    public static void main(String[] args) {
        var keyboard = new Scanner(in);
        out.print("Which verse?");
        int verse = keyboard.nextInt();
        String NoVerse = "No such verse. Please try again.";
        String reply;
        switch (verse) {
            case 1:
                reply = "That's because he has no brain.";
                break;
            case 2:
                reply = "That's because he is a pain.";
                break;
            case 3:
                reply = "Cause this is the last refrain.";
                break;
            default:
                reply = "No such verse. Please try again.";
                break;
        }
        if (reply.equals(NoVerse)) {
            out.println(reply);
        } else {
            out.println(reply);
            out.println("Oh, oh, oh, oh");
        }
        keyboard.close();
    }
}