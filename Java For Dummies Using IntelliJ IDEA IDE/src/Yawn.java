//Java For Dummies Listing 6-2: The World's Most Boring for Loop

import static java.lang.System.out;

public class Yawn {
    public static void main(String[] args) {
        for (int count = 0; count <= 10; count++) {
            out.println("The value of count is " + count + ".");
        }
        out.println("Done!");
    }
}