import java.util.Scanner;

/*
 * This code does NOT work
 */
public class FirestAttempt {
    public static void main(String[]args) {
        var keyboard = new Scanner(System.in);
        char symbol = ' ';

        while (symbol != '@') {
            symbol = keyboard.findWithinHorizon(".", 0).charAt(0);
            System.out.print(symbol);
        }
        System.out.println();

        keyboard.close();
    }

}
