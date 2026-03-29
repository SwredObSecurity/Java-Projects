import java.util.Scanner;

/*
 * This code almost works, but it makes a tiny error
 */
public class SecondAttempt {
    public static void main(String[]args) {
        var keyboard = new Scanner(System.in);
        char symbol = ' ';

        while (symbol != '@') {
            System.out.print(symbol);
            symbol = keyboard.findWithinHorizon(".", 0).charAt(0);
        }

        System.out.println();
        keyboard.close();
    }

}
