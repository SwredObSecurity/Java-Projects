//Java For Dummies Listing 5-7: Out with the Old "out.println"

import java.util.Scanner;

import static java.lang.System.in;
import static java.lang.System.out;

public class MakingAGoodExpression {
    public static void main(String[] args) {
        var keyboard = new Scanner(in);
        out.print("Which verse?");
        int verse = keyboard.nextInt();
        String NoVerse = "No such verse. Please try again.";

        String reply = switch (verse) {
            case 1 -> "That's because he has no brain.";
            case 2 -> "That's because he is a pain.";
            case 3 -> "Cause this is the last refrain.";
            default -> "No such verse. Please try again.";
        };
        if (reply.equals(NoVerse)) {
            out.println(reply);
        } else {
            out.println(reply);
            out.println("Oh, oh, oh, oh");
        }
        keyboard.close();
    }
}