//Java For Dummies Listing 5-9: A switch statement with Fall-Through

import java.util.Scanner;

import static java.lang.System.in;
import static java.lang.System.out;

public class FallingForYou {
    public static void main(String[] args) {
        var keyboard = new Scanner(in);
        out.print("Which verse (one,two,three) ");
        int verse = Integer.parseInt(keyboard.next());
        String reply = "";
        switch (verse) {
            case 3:
                reply = "Last refrain, last refrain," + "He's a pain, he's a pain," + "Has no brain, has no brain";
                break;
            case 2:
                reply = "He's a pain, he's a pain," + "Has no brain, has no brain";
                break;
            case 1:
                reply = "Has no brain, has no brain";
                break;
        }
        if (verse != 1 && verse != 2 && verse != 3) {
            out.println("Incorrect verse. Please try again.");
        } else {
            out.println(reply);
            out.println("In the rain, in the rain.");
            out.println("Oh, oh, oh, oh");
        }
        keyboard.close();
    }
}